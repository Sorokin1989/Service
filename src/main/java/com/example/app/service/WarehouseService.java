package com.example.app.service;

import com.example.app.entity.Socks;
import com.example.app.entity.Warehouse;
import com.example.app.exception.EntityNotFoundException;
import com.example.app.repository.WarehouseRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@RequiredArgsConstructor
@Transactional
@Service
public class WarehouseService {

    private final WarehouseRepository warehouseRepository;

    public Warehouse addQuantity(Socks socks, Integer quantity) {

        Warehouse warehouse = warehouseRepository.findBySocks(socks)
                .orElseGet(() -> {
                    Warehouse newWarehouse = new Warehouse();
                    newWarehouse.setSocks(socks);
                    newWarehouse.setQuantity(0);
                    return newWarehouse;
                });

        warehouse.setQuantity(warehouse.getQuantity() + quantity);
        return warehouseRepository.save(warehouse);

    }

    public Warehouse deleteQuantity(Socks socks, Integer quantity) {

        Warehouse warehouse = warehouseRepository.findBySocks(socks)
                .orElseThrow(() -> new EntityNotFoundException("Носки  цветом "
                        + socks.getColor() + " и содержанием хлопка  " + socks.getCottonPart() + " не найдены"));

        if (quantity > warehouse.getQuantity()) {
            throw new IllegalArgumentException("Количество удаляемых носков больше чем есть на складе.");
        }

        warehouse.setQuantity(warehouse.getQuantity() - quantity);
        return warehouseRepository.save(warehouse);
    }

    public List<Warehouse> getAllSocks() {
        return warehouseRepository.findAllWithSocks();
    }
}
