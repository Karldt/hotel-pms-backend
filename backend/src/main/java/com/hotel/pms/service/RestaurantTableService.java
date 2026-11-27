package com.hotel.pms.service;

import com.hotel.pms.model.RestaurantTable;
import com.hotel.pms.repository.RestaurantTableRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RestaurantTableService {

    private final RestaurantTableRepository tableRepository;

    public RestaurantTableService(RestaurantTableRepository tableRepository) {
        this.tableRepository = tableRepository;
    }

    public List<RestaurantTable> getAll() {
        return tableRepository.findAll();
    }

    public List<RestaurantTable> getByStatus(RestaurantTable.TableStatus status) {
        return tableRepository.findByStatus(status);
    }

    public RestaurantTable getById(Long id) {
        return tableRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Mesa no encontrada con id: " + id));
    }

    public RestaurantTable create(RestaurantTable table) {
        if (table.getStatus() == null) {
            table.setStatus(RestaurantTable.TableStatus.LIBRE);
        }
        return tableRepository.save(table);
    }

    public RestaurantTable update(Long id, RestaurantTable updated) {
        RestaurantTable existing = getById(id);
        existing.setTableNumber(updated.getTableNumber());
        existing.setCapacity(updated.getCapacity());
        existing.setStatus(updated.getStatus());
        existing.setLocation(updated.getLocation());
        return tableRepository.save(existing);
    }

    public RestaurantTable changeStatus(Long id, RestaurantTable.TableStatus newStatus) {
        RestaurantTable table = getById(id);
        table.setStatus(newStatus);
        return tableRepository.save(table);
    }

    public void delete(Long id) {
        if (!tableRepository.existsById(id)) {
            throw new IllegalArgumentException("Mesa no encontrada con id: " + id);
        }
        tableRepository.deleteById(id);
    }
}