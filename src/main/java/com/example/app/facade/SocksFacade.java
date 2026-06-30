package com.example.app.facade;

import com.example.app.dto.SocksDto;
import com.example.app.dto.SocksQuantityDto;
import com.example.app.entity.Socks;
import com.example.app.entity.Warehouse;
import com.example.app.enums.CompareOperation;
import com.example.app.service.SocksService;
import com.example.app.service.WarehouseService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

@RequiredArgsConstructor
@Service
public class SocksFacade {

    private final SocksService socksService;
    private final WarehouseService warehouseService;

    public SocksQuantityDto registerIncome(@Valid @RequestBody SocksQuantityDto socksQuantityDto) {

        Socks socks = socksService.findOrCreate(socksQuantityDto.getColor(), socksQuantityDto.getCottonPart());

        Warehouse warehouse = warehouseService.addQuantity(socks, socksQuantityDto.getQuantity());

        return new SocksQuantityDto(socks.getColor(), socks.getCottonPart(), warehouse.getQuantity());
    }

    public SocksQuantityDto registerOutcome(@Valid @RequestBody SocksQuantityDto socksQuantityDto) {

        Socks socks = socksService.findSocks(socksQuantityDto.getColor(), socksQuantityDto.getCottonPart());


        Warehouse warehouse = warehouseService.deleteQuantity(socks, socksQuantityDto.getQuantity());

        return new SocksQuantityDto(socks.getColor(), socks.getCottonPart(), warehouse.getQuantity());
    }

    public List<SocksDto> getAllFiltered(String operation, String color,
                                         Integer cottonPart) {

        if (color == null || cottonPart == null) {
            return socksService.getAll();
        }

        if (operation.equals(CompareOperation.moreThan.name())) {
            return warehouseService.getAllByColorAndCottonPartMoreThan(color, cottonPart);
        }
        if (operation.equals(CompareOperation.lessThan.name())) {
            return warehouseService.getAllByColorAndCottonPartLessThan(color, cottonPart);
        }
        if (operation.equals(CompareOperation.equal.name())) {
            return warehouseService.getByAllEqualOperation(color, cottonPart);
        }

        return socksService.getAll();
    }

    public void deleteAll() {

        socksService.deleteAll();
    }

    public SocksDto deleteById(Long id) {
        return socksService.deleteById(id);
    }


    public List<SocksDto> getAll() {
        return socksService.getAll();
    }

    public SocksDto addSock(SocksDto socksDto){
        return socksService.addSock(socksDto);
    }

    public SocksDto getSocksById(Long id){
        return socksService.getSocksById(id);
    }
}