package com.hotel.pms.service;

import com.hotel.pms.model.Charge;
import com.hotel.pms.model.Folio;
import com.hotel.pms.model.Guest;
import com.hotel.pms.model.OrderItem;
import com.hotel.pms.model.Reservation;
import com.hotel.pms.model.RestaurantOrder;
import com.hotel.pms.model.RestaurantProduct;
import com.hotel.pms.repository.ChargeRepository;
import com.hotel.pms.repository.FolioRepository;
import com.hotel.pms.repository.GuestRepository;
import com.hotel.pms.repository.OrderItemRepository;
import com.hotel.pms.repository.RestaurantOrderRepository;
import com.hotel.pms.repository.RestaurantProductRepository;
import com.hotel.pms.repository.RestaurantTableRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class RestaurantOrderServiceTest {

    @Mock
    private RestaurantOrderRepository orderRepository;

    @Mock
    private RestaurantTableRepository tableRepository;

    @Mock
    private FolioRepository folioRepository;

    @Mock
    private ChargeRepository chargeRepository;

    @Mock
    private GuestRepository guestRepository;

    @Mock
    private RestaurantProductRepository productRepository;

    @Mock
    private OrderItemRepository itemRepository;

    @InjectMocks
    private RestaurantOrderService service;

    private RestaurantOrder sampleOrder;
    private RestaurantProduct product1;
    private RestaurantProduct product2;

    @BeforeEach
    void setUp() {
        sampleOrder = new RestaurantOrder();
        sampleOrder.setId(1L);
        sampleOrder.setStatus(RestaurantOrder.OrderStatus.ABIERTA);
        sampleOrder.setSubtotal(BigDecimal.ZERO);
        sampleOrder.setTaxAmount(BigDecimal.ZERO);
        sampleOrder.setTotalAmount(BigDecimal.ZERO);

        product1 = new RestaurantProduct();
        product1.setId(10L);
        product1.setName("Hamburguesa");
        product1.setPrice(new BigDecimal("10000.00"));
        product1.setTaxRate(new BigDecimal("19.00"));
        product1.setActive(true);

        product2 = new RestaurantProduct();
        product2.setId(11L);
        product2.setName("Gaseosa");
        product2.setPrice(new BigDecimal("5000.00"));
        product2.setTaxRate(new BigDecimal("19.00"));
        product2.setActive(true);
    }

    @Test
    void addItem_TwoItems_ShouldCalculateTotalsExactly() {
        List<OrderItem> savedItems = new ArrayList<>();
        when(orderRepository.findById(1L)).thenReturn(Optional.of(sampleOrder));
        when(productRepository.findById(10L)).thenReturn(Optional.of(product1));
        when(productRepository.findById(11L)).thenReturn(Optional.of(product2));
        when(itemRepository.save(any(OrderItem.class))).thenAnswer(inv -> {
            OrderItem it = inv.getArgument(0);
            savedItems.add(it);
            return it;
        });
        when(itemRepository.findByOrderId(1L)).thenAnswer(inv -> new ArrayList<>(savedItems));
        when(orderRepository.save(any(RestaurantOrder.class))).thenAnswer(inv -> inv.getArgument(0));

        service.addItem(1L, 10L, 2, null, null);
        RestaurantOrder result = service.addItem(1L, 11L, 1, null, null);

        // subtotal: 10000*2 + 5000*1 = 25000
        assertEquals(0, new BigDecimal("25000.00").compareTo(result.getSubtotal()));
        // tax: 20000*0.19 + 5000*0.19 = 3800 + 950 = 4750
        assertEquals(0, new BigDecimal("4750.00").compareTo(result.getTaxAmount()));
        // total: 29750
        assertEquals(0, new BigDecimal("29750.00").compareTo(result.getTotalAmount()));
    }

    @Test
    void closeOrder_EmptyOrder_ShouldThrowIllegalArgumentException() {
        when(orderRepository.findById(1L)).thenReturn(Optional.of(sampleOrder));
        when(itemRepository.findByOrderId(1L)).thenReturn(List.of());

        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class, () -> {
            service.closeOrder(1L);
        });
        assertTrue(ex.getMessage().toLowerCase().contains("vacía") || ex.getMessage().toLowerCase().contains("vacia"));
        verify(orderRepository, never()).save(any(RestaurantOrder.class));
    }

    @Test
    void addItem_ToClosedOrder_ShouldThrowIllegalArgumentException() {
        sampleOrder.setStatus(RestaurantOrder.OrderStatus.CERRADA);
        when(orderRepository.findById(1L)).thenReturn(Optional.of(sampleOrder));

        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class, () -> {
            service.addItem(1L, 10L, 1, null, null);
        });
        assertTrue(ex.getMessage().toLowerCase().contains("abierta") || ex.getMessage().toLowerCase().contains("modificar"));
        verify(itemRepository, never()).save(any(OrderItem.class));
    }

    @Test
    void postChargeToRoom_WithClosedOrderAndActiveFolio_ShouldCreateCharge() {
        RestaurantOrder order = new RestaurantOrder();
        order.setId(1L);
        order.setStatus(RestaurantOrder.OrderStatus.CERRADA);
        order.setSubtotal(new BigDecimal("25000.00"));
        order.setTaxAmount(new BigDecimal("4750.00"));

        Reservation reservation = new Reservation();
        reservation.setStatus("EN_CURSO");

        Folio folio = new Folio();
        folio.setId(99L);
        folio.setStatus("ABIERTO");
        folio.setTotalAmount(BigDecimal.ZERO);
        folio.setReservation(reservation);
        order.setFolio(folio);

        when(orderRepository.findById(1L)).thenReturn(Optional.of(order));
        when(chargeRepository.save(any(Charge.class))).thenAnswer(inv -> inv.getArgument(0));
        when(folioRepository.save(any(Folio.class))).thenAnswer(inv -> inv.getArgument(0));

        Charge saved = service.postChargeToRoom(1L);

        assertNotNull(saved);
        assertEquals("RESTAURANT", saved.getOutlet());
        assertEquals(new BigDecimal("25000.00"), saved.getAmount());
        assertEquals(new BigDecimal("4750.00"), saved.getTaxAmount());
        verify(chargeRepository, times(1)).save(any(Charge.class));
        verify(folioRepository, times(1)).save(folio);
        assertEquals(new BigDecimal("29750.00"), folio.getTotalAmount());
    }

    @Test
    void calculateSplit_WithAssignedGuests_ShouldReturnExactTotals() {
        Guest g1 = new Guest();
        g1.setId(10L);
        Guest g2 = new Guest();
        g2.setId(20L);

        OrderItem item1 = new OrderItem();
        item1.setLineTotal(new BigDecimal("23800.00"));
        item1.setAssignedGuest(g1);

        OrderItem item2 = new OrderItem();
        item2.setLineTotal(new BigDecimal("5950.00"));
        item2.setAssignedGuest(g2);

        OrderItem item3 = new OrderItem();
        item3.setLineTotal(new BigDecimal("1000.00"));
        item3.setAssignedGuest(null);

        when(itemRepository.findByOrderId(1L)).thenReturn(List.of(item1, item2, item3));

        java.util.Map<Long, BigDecimal> split = service.calculateSplit(1L);

        assertEquals(0, new BigDecimal("23800.00").compareTo(split.get(10L)));
        assertEquals(0, new BigDecimal("5950.00").compareTo(split.get(20L)));
        assertEquals(0, new BigDecimal("1000.00").compareTo(split.get(0L)));
    }
}