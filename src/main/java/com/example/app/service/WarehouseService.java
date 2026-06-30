package com.example.app.service;

import com.example.app.dto.SocksDto;
import com.example.app.dto.SocksQuantityDto;
import com.example.app.entity.Socks;
import com.example.app.entity.Warehouse;
import com.example.app.exception.EntityNotFoundException;
import com.example.app.mapper.SocksMapper;
import com.example.app.repository.WarehouseRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@RequiredArgsConstructor
@Service
public class WarehouseService {

    private final WarehouseRepository warehouseRepository;
    private final SocksMapper socksMapper;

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


    public List<SocksDto> getAllByColorAndCottonPartMoreThan(String color, Integer cottonPart) {

        List<Warehouse> findWarehouse = warehouseRepository.findBySocksColorAndSocksCottonPartGreaterThan(color, cottonPart);
        return mapWarehouseToSocksDto(findWarehouse);
    }



    public List<SocksDto> getAllByColorAndCottonPartLessThan(String color, Integer cottonPart) {
        List<Warehouse> findWarehouse = warehouseRepository.findBySocksColorAndSocksCottonPartLessThan(color, cottonPart);
        return mapWarehouseToSocksDto(findWarehouse);
    }


    public List<SocksDto> getByAllEqualOperation(String color, Integer cottonPart) {
        List<Warehouse> findWarehouse = warehouseRepository.findBySocksColorAndSocksCottonPartEquals(color, cottonPart);
       return mapWarehouseToSocksDto(findWarehouse);
    }

    private List<SocksDto> mapWarehouseToSocksDto(List<Warehouse> findWarehouse){
        List<SocksDto> findSocksDtos = new ArrayList<>();

        if (findWarehouse.isEmpty()) {
            return findSocksDtos;
        }

        for (Warehouse warehouse : findWarehouse) {
            Socks socks = warehouse.getSocks();
            SocksDto findSocksDto = socksMapper.socksToSocksDto(socks);
            findSocksDtos.add(findSocksDto);
        }

        return findSocksDtos;
    }
}
