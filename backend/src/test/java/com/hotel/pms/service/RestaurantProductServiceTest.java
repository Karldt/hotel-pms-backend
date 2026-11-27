package com.hotel.pms.service;

import com.hotel.pms.model.RestaurantProduct;
import com.hotel.pms.repository.RestaurantProductRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class RestaurantProductServiceTest {

    @Mock
    private RestaurantProductRepository productRepository;

    @InjectMocks
    private RestaurantProductService service;

    private RestaurantProduct sampleProduct;

    @BeforeEach
    void setUp() {
        sampleProduct = new RestaurantProduct();
        sampleProduct.setId(1L);
        sampleProduct.setName("Hamburguesa");
        sampleProduct.setCategory(RestaurantProduct.Category.FOOD);
        sampleProduct.setPrice(new BigDecimal("15000.00"));
        sampleProduct.setTaxRate(new BigDecimal("19.00"));
        sampleProduct.setOutlet(RestaurantProduct.Outlet.RESTAURANT);
        sampleProduct.setActive(true);
    }

    @Test
    void getAll_ShouldReturnList() {
        when(productRepository.findAll()).thenReturn(Arrays.asList(sampleProduct));
        List<RestaurantProduct> result = service.getAll();
        assertEquals(1, result.size());
        assertEquals("Hamburguesa", result.get(0).getName());
        verify(productRepository, times(1)).findAll();
    }

    @Test
    void create_ShouldSetActiveTrueWhenNullAndSave() {
        RestaurantProduct newProduct = new RestaurantProduct();
        newProduct.setName("Gaseosa");
        newProduct.setCategory(RestaurantProduct.Category.DRINK);
        newProduct.setPrice(new BigDecimal("5000.00"));
        newProduct.setOutlet(RestaurantProduct.Outlet.BAR);
        newProduct.setActive(null);

        when(productRepository.save(any(RestaurantProduct.class))).thenAnswer(inv -> inv.getArgument(0));

        RestaurantProduct saved = service.create(newProduct);

        assertTrue(saved.getActive());
        verify(productRepository, times(1)).save(any(RestaurantProduct.class));
    }

    @Test
    void getByOutlet_ShouldFilterByOutlet() {
        when(productRepository.findByOutlet(RestaurantProduct.Outlet.BAR)).thenReturn(Arrays.asList(sampleProduct));
        List<RestaurantProduct> result = service.getByOutlet(RestaurantProduct.Outlet.BAR);
        assertEquals(1, result.size());
        verify(productRepository, times(1)).findByOutlet(RestaurantProduct.Outlet.BAR);
    }

    @Test
    void delete_WhenNotFound_ShouldThrow() {
        when(productRepository.existsById(99L)).thenReturn(false);
        assertThrows(IllegalArgumentException.class, () -> service.delete(99L));
        verify(productRepository, never()).deleteById(anyLong());
    }
}