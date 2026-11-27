package com.hotel.pms.service;

import com.hotel.pms.model.RestaurantTable;
import com.hotel.pms.repository.RestaurantTableRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class RestaurantTableServiceTest {

    @Mock
    private RestaurantTableRepository tableRepository;

    @InjectMocks
    private RestaurantTableService service;

    private RestaurantTable sampleTable;

    @BeforeEach
    void setUp() {
        sampleTable = new RestaurantTable();
        sampleTable.setId(1L);
        sampleTable.setTableNumber("M1");
        sampleTable.setCapacity(4);
        sampleTable.setStatus(RestaurantTable.TableStatus.LIBRE);
    }

    @Test
    void create_ShouldSetLibreWhenStatusNullAndSave() {
        RestaurantTable newTable = new RestaurantTable();
        newTable.setTableNumber("M2");
        newTable.setCapacity(2);
        newTable.setStatus(null);

        when(tableRepository.save(any(RestaurantTable.class))).thenAnswer(inv -> inv.getArgument(0));

        RestaurantTable saved = service.create(newTable);

        assertEquals(RestaurantTable.TableStatus.LIBRE, saved.getStatus());
        verify(tableRepository, times(1)).save(any(RestaurantTable.class));
    }

    @Test
    void changeStatus_ShouldUpdateAndSave() {
        when(tableRepository.findById(1L)).thenReturn(Optional.of(sampleTable));
        when(tableRepository.save(any(RestaurantTable.class))).thenAnswer(inv -> inv.getArgument(0));

        RestaurantTable updated = service.changeStatus(1L, RestaurantTable.TableStatus.OCUPADA);

        assertEquals(RestaurantTable.TableStatus.OCUPADA, updated.getStatus());
        verify(tableRepository, times(1)).save(sampleTable);
    }

    @Test
    void getByStatus_ShouldFilterByStatus() {
        when(tableRepository.findByStatus(RestaurantTable.TableStatus.LIBRE)).thenReturn(Arrays.asList(sampleTable));
        List<RestaurantTable> result = service.getByStatus(RestaurantTable.TableStatus.LIBRE);
        assertEquals(1, result.size());
        verify(tableRepository, times(1)).findByStatus(RestaurantTable.TableStatus.LIBRE);
    }

    @Test
    void delete_WhenNotFound_ShouldThrow() {
        when(tableRepository.existsById(99L)).thenReturn(false);
        assertThrows(IllegalArgumentException.class, () -> service.delete(99L));
        verify(tableRepository, never()).deleteById(anyLong());
    }
}