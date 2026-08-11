package com.example.app.service;

import com.example.app.dto.SocksCreateDto;
import com.example.app.dto.SocksDto;
import com.example.app.dto.SocksPatchDto;
import com.example.app.dto.SocksQuantityDto;
import com.example.app.entity.Socks;
import com.example.app.entity.Warehouse;
import com.example.app.exception.EntityNotFoundException;
import com.example.app.exception.SocksExistsException;
import com.example.app.mapper.SocksMapper;
import com.example.app.repository.SocksRepository;
import com.example.app.repository.WarehouseRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@RequiredArgsConstructor
@Service
public class SocksService {


    private final SocksRepository socksRepository;
    private final SocksMapper socksMapper;
    private final WarehouseRepository warehouseRepository;


    public SocksCreateDto addSock(SocksDto socksDto) {
        if (socksRepository.existsByColorAndCottonPart(socksDto.getColor(), socksDto.getCottonPart())) {
            throw new SocksExistsException("Такие носки уже существуют!");
        }
        Socks createSocks = socksMapper.socksDtoToSocks(socksDto);
        Socks saved = socksRepository.save(createSocks);
        return socksMapper.socksToSocksCreateDto(saved);
    }

    public SocksDto getSocksById(Long id) {
        if (id == null || id <= 0) {
            throw new IllegalArgumentException("Такой ID некорректный");
        }
        Socks findSocks = socksRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Носки с ID " + id + " не найдены"));
        return socksMapper.socksToSocksDto(findSocks);
    }


    public List<SocksDto> getAll() {
        List<Socks> findSocksList = socksRepository.findAll();


        return socksMapper.socksListToListOfSocksDTO(findSocksList);
    }

    public List<SocksQuantityDto> getAllSocks() {

        List<Warehouse> warehouses = warehouseRepository.findAllWithSocks();

        return socksMapper.warehouseListToSocksQuantityDtoList(warehouses);
    }


    public List<SocksQuantityDto> getSocksByColorQuantity(String color) {
        List<Warehouse> warehouses = warehouseRepository.findBySocksColor(color);
        return socksMapper.warehouseListToSocksQuantityDtoList(warehouses);
    }

    public List<SocksDto> getAllByCottonPart(Integer cottonPart) {
        List<Socks> findSocks = socksRepository.findByCottonPart(cottonPart);
        return socksMapper.socksListToListOfSocksDTO(findSocks);
    }


    public void deleteAll() {
        socksRepository.deleteAll();
    }


    public SocksPatchDto partialUpdateSocks(Long id, SocksPatchDto socksPatchDto) {

        Socks findSocks = socksRepository.findById(id).orElseThrow(() ->
                new EntityNotFoundException("Нет такого элемента"));

        boolean hasUpdates = false;

        if (socksPatchDto.getColor() != null && !socksPatchDto.getColor().isBlank() &&
                !socksPatchDto.getColor().equals(findSocks.getColor())) {
            findSocks.setColor(socksPatchDto.getColor());
            hasUpdates = true;
        }
        if (socksPatchDto.getCottonPart() != null && !socksPatchDto.getCottonPart().equals(findSocks.getCottonPart())) {
            findSocks.setCottonPart(socksPatchDto.getCottonPart());
            hasUpdates = true;
        }

        if (!hasUpdates) {
            throw new IllegalArgumentException("Не было изменений для обновления.");
        }
        socksRepository.save(findSocks);

        SocksPatchDto updateSocks = socksMapper.socksToPatchDto(findSocks);
        return updateSocks;
    }

    public SocksDto putSocks(Long id, SocksDto socksDto) {

        Socks findSocks = socksRepository.findById(id).orElseThrow(() ->
                new EntityNotFoundException("Нет такого элемента"));

        findSocks.setColor(socksDto.getColor());
        findSocks.setCottonPart(socksDto.getCottonPart());

        socksRepository.save(findSocks);

        return socksMapper.socksToSocksDto(findSocks);


    }

    public SocksDto deleteById(Long id) {
        Socks deleteSocks = socksRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Элемента нет в базе данных."));
        warehouseRepository.deleteById(id);
        socksRepository.delete(deleteSocks);
        return socksMapper.socksToSocksDto(deleteSocks);

    }


    public Socks findOrCreate(String color, Integer cottonPart) {

        return socksRepository.findByColorAndCottonPart(color, cottonPart).
                orElseGet(() ->
                {
                    Socks socks = new Socks();
                    socks.setColor(color);
                    socks.setCottonPart(cottonPart);
                    return socksRepository.save(socks);
                });

    }

    public Socks findSocks(String color, Integer cottonPart) {
        return socksRepository.findByColorAndCottonPart(color, cottonPart).
                orElseThrow(() -> new EntityNotFoundException("Такие носки не найдены!"));
    }

    public List<SocksQuantityDto> findSocksByFilters(String color, String operation, Integer cottonPart) {
        return socksRepository.findByFilter(color, operation, cottonPart);
    }

}

