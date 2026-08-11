package com.example.app.facade;

import com.example.app.dto.SocksCreateDto;
import com.example.app.dto.SocksDto;
import com.example.app.dto.SocksPatchDto;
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

import static com.example.app.utils.Constant.*;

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

    public List<SocksQuantityDto> getAllFiltered(CompareOperation operation, String color,
                                                 Integer cottonPart) {
        if (color == null && cottonPart == null) {
            return socksService.getAllSocks();
        }

        if (color == null && operation != null) {
            return switch (operation.toString()) {
                case MORE_THAN_OPERATION, LESS_THAN_OPERATION, EQUAL_OPERATION ->
                        socksService.findSocksByFilters(null, operation.toString(), cottonPart);
                default -> throw new IllegalArgumentException("Unexpected value: " + operation);
            };
        }

        if (color != null && operation == null && cottonPart == null) {
            return socksService.findSocksByFilters(color, null, null);
        }

        return switch (operation.toString()) {
            case MORE_THAN_OPERATION, LESS_THAN_OPERATION, EQUAL_OPERATION ->
                    socksService.findSocksByFilters(color, operation.toString(), cottonPart);
            default -> throw new IllegalArgumentException("Unexpected value: " + operation);
        };

    }

    public void deleteAll() {

        socksService.deleteAll();
    }

    public SocksDto deleteById(Long id) {
        return socksService.deleteById(id);
    }


    public List<SocksQuantityDto> getAll() {
        return socksService.getAllSocks();
    }

    public SocksCreateDto addSock(SocksDto socksDto) {
        return socksService.addSock(socksDto);
    }

    public SocksDto getSocksById(Long id) {
        return socksService.getSocksById(id);
    }

    public SocksPatchDto patchSocks(Long id, SocksPatchDto socksPatchDto) {
        return socksService.partialUpdateSocks(id, socksPatchDto);
    }

    public SocksDto updateSocksFull(Long id, SocksDto socksDto) {
        return socksService.putSocks(id, socksDto);
    }
}