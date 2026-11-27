package com.hotel.pms.service;

import com.hotel.pms.model.Charge;
import com.hotel.pms.model.Guest;
import com.hotel.pms.model.OrderItem;
import com.hotel.pms.model.RestaurantOrder;
import com.hotel.pms.model.RestaurantProduct;
import com.hotel.pms.model.RestaurantTable;
import com.hotel.pms.repository.ChargeRepository;
import com.hotel.pms.repository.FolioRepository;
import com.hotel.pms.repository.GuestRepository;
import com.hotel.pms.repository.OrderItemRepository;
import com.hotel.pms.repository.RestaurantOrderRepository;
import com.hotel.pms.repository.RestaurantProductRepository;
import com.hotel.pms.repository.RestaurantTableRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Service
public class RestaurantOrderService {

    private final RestaurantOrderRepository orderRepository;
    private final RestaurantTableRepository tableRepository;
    private final GuestRepository guestRepository;
    private final RestaurantProductRepository productRepository;
    private final OrderItemRepository itemRepository;
    private final FolioRepository folioRepository;
    private final ChargeRepository chargeRepository;

    public RestaurantOrderService(RestaurantOrderRepository orderRepository,
                                 RestaurantTableRepository tableRepository,
                                 GuestRepository guestRepository,
                                 RestaurantProductRepository productRepository,
                                 OrderItemRepository itemRepository,
                                 FolioRepository folioRepository,
                                 ChargeRepository chargeRepository) {
        this.orderRepository = orderRepository;
        this.tableRepository = tableRepository;
        this.guestRepository = guestRepository;
        this.productRepository = productRepository;
        this.itemRepository = itemRepository;
        this.folioRepository = folioRepository;
        this.chargeRepository = chargeRepository;
    }

    public RestaurantOrder createOrder(Long tableId, Long guestId, Long folioId, String waiterName) {
        RestaurantOrder order = new RestaurantOrder();
        order.setSubtotal(BigDecimal.ZERO);
        order.setTaxAmount(BigDecimal.ZERO);
        order.setTotalAmount(BigDecimal.ZERO);
        order.setStatus(RestaurantOrder.OrderStatus.ABIERTA);
        order.setWaiterName(waiterName);

        if (tableId != null) {
            RestaurantTable table = tableRepository.findById(tableId)
                    .orElseThrow(() -> new IllegalArgumentException("Mesa no encontrada con id: " + tableId));
            order.setTable(table);
            table.setStatus(RestaurantTable.TableStatus.OCUPADA);
            tableRepository.save(table);
        }
        if (guestId != null) {
            Guest guest = guestRepository.findById(guestId)
                    .orElseThrow(() -> new IllegalArgumentException("Huésped no encontrado con id: " + guestId));
            order.setGuest(guest);
        }
        if (folioId != null) {
            com.hotel.pms.model.Folio folio = folioRepository.findById(folioId)
                    .orElseThrow(() -> new IllegalArgumentException("Folio no encontrado con id: " + folioId));
            order.setFolio(folio);
        }

        return orderRepository.save(order);
    }

    public RestaurantOrder getOrder(Long orderId) {
        return orderRepository.findById(orderId)
                .orElseThrow(() -> new IllegalArgumentException("Orden no encontrada con id: " + orderId));
    }

    public com.hotel.pms.dto.RestaurantOrderResponseDTO getOrderResponse(Long orderId) {
        RestaurantOrder order = getOrder(orderId);
        com.hotel.pms.dto.RestaurantOrderResponseDTO dto = new com.hotel.pms.dto.RestaurantOrderResponseDTO();
        dto.setId(order.getId());
        dto.setTableId(order.getTable() != null ? order.getTable().getId() : null);
        dto.setTableNumber(order.getTable() != null ? order.getTable().getTableNumber() : null);
        dto.setGuestId(order.getGuest() != null ? order.getGuest().getId() : null);
        dto.setGuestName(order.getGuest() != null ? order.getGuest().getFullName() : null);
        dto.setFolioId(order.getFolio() != null ? order.getFolio().getId() : null);
        dto.setWaiterName(order.getWaiterName());
        dto.setStatus(order.getStatus());
        dto.setSubtotal(order.getSubtotal());
        dto.setTaxAmount(order.getTaxAmount());
        dto.setTotalAmount(order.getTotalAmount());
        dto.setCreatedAt(order.getCreatedAt());
        dto.setUpdatedAt(order.getUpdatedAt());

        java.util.List<com.hotel.pms.dto.RestaurantOrderResponseDTO.Item> items = new java.util.ArrayList<>();
        for (OrderItem item : itemRepository.findByOrderId(orderId)) {
            com.hotel.pms.dto.RestaurantOrderResponseDTO.Item it = new com.hotel.pms.dto.RestaurantOrderResponseDTO.Item();
            it.setId(item.getId());
            it.setProductId(item.getProduct() != null ? item.getProduct().getId() : null);
            it.setProductName(item.getProduct() != null ? item.getProduct().getName() : null);
            it.setQuantity(item.getQuantity());
            it.setUnitPrice(item.getUnitPrice());
            it.setTaxAmount(item.getTaxAmount());
            it.setLineTotal(item.getLineTotal());
            it.setNotes(item.getNotes());
            it.setAssignedGuestId(item.getAssignedGuest() != null ? item.getAssignedGuest().getId() : null);
            items.add(it);
        }
        dto.setItems(items);
        return dto;
    }

    public RestaurantOrder addItem(Long orderId, Long productId, int quantity, String notes, Long assignedGuestId) {
        if (quantity <= 0) {
            throw new IllegalArgumentException("La cantidad debe ser mayor a cero.");
        }

        RestaurantOrder order = getOrder(orderId);
        if (order.getStatus() != RestaurantOrder.OrderStatus.ABIERTA) {
            throw new IllegalArgumentException("No se puede modificar una orden que no está ABIERTA.");
        }

        RestaurantProduct product = productRepository.findById(productId)
                .orElseThrow(() -> new IllegalArgumentException("Producto no encontrado con id: " + productId));
        if (Boolean.FALSE.equals(product.getActive())) {
            throw new IllegalArgumentException("El producto no está activo: " + product.getName());
        }

        BigDecimal unitPrice = product.getPrice();
        BigDecimal lineSubtotal = unitPrice.multiply(new BigDecimal(quantity));
        BigDecimal taxRate = product.getTaxRate() != null ? product.getTaxRate() : BigDecimal.ZERO;
        BigDecimal taxAmount = lineSubtotal.multiply(taxRate)
                .divide(new BigDecimal("100"), 2, RoundingMode.HALF_UP);
        BigDecimal lineTotal = lineSubtotal.add(taxAmount);

        OrderItem item = new OrderItem();
        item.setOrder(order);
        item.setProduct(product);
        item.setQuantity(quantity);
        item.setUnitPrice(unitPrice);
        item.setTaxAmount(taxAmount);
        item.setLineTotal(lineTotal);
        item.setNotes(notes);
        if (assignedGuestId != null) {
            Guest guest = guestRepository.findById(assignedGuestId)
                    .orElseThrow(() -> new IllegalArgumentException("Huésped no encontrado con id: " + assignedGuestId));
            item.setAssignedGuest(guest);
        }

        itemRepository.save(item);

        recalculateTotals(order);
        return orderRepository.save(order);
    }

    public RestaurantOrder removeItem(Long orderId, Long itemId) {
        RestaurantOrder order = getOrder(orderId);
        if (order.getStatus() != RestaurantOrder.OrderStatus.ABIERTA) {
            throw new IllegalArgumentException("No se puede modificar una orden que no está ABIERTA.");
        }

        OrderItem item = itemRepository.findById(itemId)
                .orElseThrow(() -> new IllegalArgumentException("Ítem no encontrado con id: " + itemId));
        if (!item.getOrder().getId().equals(orderId)) {
            throw new IllegalArgumentException("El ítem no pertenece a la orden indicada.");
        }

        itemRepository.delete(item);

        recalculateTotals(order);
        return orderRepository.save(order);
    }

    public RestaurantOrder closeOrder(Long orderId) {
        RestaurantOrder order = getOrder(orderId);
        if (order.getStatus() != RestaurantOrder.OrderStatus.ABIERTA) {
            throw new IllegalArgumentException("Solo órdenes ABIERTAS pueden cerrarse.");
        }
        List<OrderItem> items = itemRepository.findByOrderId(orderId);
        if (items.isEmpty()) {
            throw new IllegalArgumentException("No se puede cerrar una orden vacía.");
        }

        order.setStatus(RestaurantOrder.OrderStatus.CERRADA);
        if (order.getTable() != null) {
            order.getTable().setStatus(RestaurantTable.TableStatus.LIBRE);
            tableRepository.save(order.getTable());
        }
        return orderRepository.save(order);
    }

    public RestaurantOrder cancelOrder(Long orderId) {
        RestaurantOrder order = getOrder(orderId);
        if (order.getStatus() == RestaurantOrder.OrderStatus.CERRADA) {
            throw new IllegalArgumentException("No se puede cancelar una orden ya cerrada.");
        }
        order.setStatus(RestaurantOrder.OrderStatus.CANCELADA);
        if (order.getTable() != null) {
            order.getTable().setStatus(RestaurantTable.TableStatus.LIBRE);
            tableRepository.save(order.getTable());
        }
        return orderRepository.save(order);
    }

    private void recalculateTotals(RestaurantOrder order) {
        List<OrderItem> items = itemRepository.findByOrderId(order.getId());
        BigDecimal subtotal = BigDecimal.ZERO;
        BigDecimal tax = BigDecimal.ZERO;
        for (OrderItem item : items) {
            subtotal = subtotal.add(item.getUnitPrice().multiply(new BigDecimal(item.getQuantity())));
            tax = tax.add(item.getTaxAmount());
        }
        order.setSubtotal(subtotal);
        order.setTaxAmount(tax);
        order.setTotalAmount(subtotal.add(tax));
    }

    public Charge postChargeToRoom(Long orderId) {
        RestaurantOrder order = getOrder(orderId);
        if (order.getStatus() != RestaurantOrder.OrderStatus.CERRADA) {
            throw new IllegalArgumentException("Solo órdenes CERRADAS pueden postearse al folio.");
        }
        com.hotel.pms.model.Folio folio = order.getFolio();
        if (folio == null) {
            throw new IllegalArgumentException("La orden no tiene un folio asociado.");
        }
        if (!"ABIERTO".equalsIgnoreCase(folio.getStatus())) {
            throw new IllegalArgumentException("No se puede postear un cargo a un folio cerrado.");
        }
        if (folio.getReservation() == null || !"EN_CURSO".equalsIgnoreCase(folio.getReservation().getStatus())) {
            throw new IllegalArgumentException("El huésped no tiene un check-in activo.");
        }

        // Determinar outlet: si todos los items son del BAR -> "BAR", si no -> "RESTAURANT"
        List<OrderItem> orderItems = itemRepository.findByOrderId(order.getId());
        boolean allBar = !orderItems.isEmpty() && orderItems.stream()
                .allMatch(oi -> oi.getProduct() != null
                        && oi.getProduct().getOutlet() == RestaurantProduct.Outlet.BAR);
        String outlet = allBar ? "BAR" : "RESTAURANT";

        Charge charge = new Charge();
        charge.setFolio(folio);
        charge.setDescription("Consumo Restaurante/Bar - Orden #" + order.getId());
        charge.setAmount(order.getSubtotal());
        charge.setTaxAmount(order.getTaxAmount());
        charge.setOutlet(outlet);
        charge.setEmployeeName(order.getWaiterName() != null ? order.getWaiterName() : "Sistema");
        Charge saved = chargeRepository.save(charge);

        BigDecimal chargeTotal = saved.getAmount().add(saved.getTaxAmount() != null ? saved.getTaxAmount() : BigDecimal.ZERO);
        if (folio.getTotalAmount() == null) {
            folio.setTotalAmount(BigDecimal.ZERO);
        }
        folio.setTotalAmount(folio.getTotalAmount().add(chargeTotal));
        folioRepository.save(folio);

        return saved;
    }

    public Map<Long, BigDecimal> calculateSplit(Long orderId) {
        List<OrderItem> items = itemRepository.findByOrderId(orderId);
        Map<Long, BigDecimal> totals = new LinkedHashMap<>();
        for (OrderItem item : items) {
            Long guestId = item.getAssignedGuest() != null ? item.getAssignedGuest().getId() : 0L;
            BigDecimal lineTotal = item.getLineTotal() != null ? item.getLineTotal() : BigDecimal.ZERO;
            totals.merge(guestId, lineTotal, BigDecimal::add);
        }
        return totals;
    }
}