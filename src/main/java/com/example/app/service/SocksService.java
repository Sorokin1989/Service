package com.example.app.service;

import com.example.app.dto.SocksDto;
import com.example.app.entity.Socks;
import com.example.app.exception.EntityNotFoundException;
import com.example.app.facade.SocksFacade;
import com.example.app.mapper.SocksMapper;
import com.example.app.repository.SocksRepository;
import com.example.app.repository.WarehouseRepository;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@RequiredArgsConstructor
@Service
public class SocksService {


    private final SocksRepository socksRepository;
    private final SocksMapper socksMapper;


    public SocksDto addSock(SocksDto socksDto) {

        Socks createSocks = socksMapper.socksDtoToSocks(socksDto);
        socksRepository.save(createSocks);
        return socksMapper.socksToSocksDto(createSocks);

    }

    public SocksDto getSocksById(Long id) {
        if (id == null || id <= 0) {
            throw new IllegalArgumentException("Такой ID некорректный");
        }
        Socks findSocks = socksRepository.findById(id).orElseThrow(() -> new EntityNotFoundException("Носки с ID " + id + " не найдены"));
        return socksMapper.socksToSocksDto(findSocks);
    }


    public List<SocksDto> getAll() {
        List<Socks> findSocksList = socksRepository.findAll();
      return socksMapper.socksListToListOfSocksDTO(findSocksList);
    }


    public void deleteAll() {
        socksRepository.deleteAll();
    }


    public SocksDto updateSocks(Long id,SocksDto socksDto) {

        Socks findSocks = socksRepository.findById(id).orElseThrow(() -> new EntityNotFoundException("Нет такого элемента"));

        boolean hasUpdates = false;

        if (socksDto.getColor() != null && !socksDto.getColor().isBlank()) {
            findSocks.setColor(socksDto.getColor());
            hasUpdates = true;
        }
        if (socksDto.getCottonPart() != null) {
            findSocks.setCottonPart(socksDto.getCottonPart());
            hasUpdates = true;
        }

        if (!hasUpdates) {
            throw new IllegalArgumentException("Не было изменений для обновления.");
        }
        socksRepository.save(findSocks);

        SocksDto updateSocks = socksMapper.socksToSocksDto(findSocks);
        return updateSocks;
    }

    public SocksDto deleteById(Long id) {
        Socks deleteSocks = socksRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Элемента нет в базе данных."));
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
}

