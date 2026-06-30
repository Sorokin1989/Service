package com.example.app.controller;

import com.example.app.dto.SocksDto;
import com.example.app.dto.SocksQuantityDto;
import com.example.app.entity.Socks;
import com.example.app.facade.SocksFacade;
import com.example.app.service.SocksService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/socks")
public class SocksController {

    private final SocksService socksService;
    private final SocksFacade socksFacade;

    @Autowired
    public SocksController(SocksService socksService, SocksFacade socksFacade) {
        this.socksService = socksService;
        this.socksFacade = socksFacade;
    }


    @PostMapping("/")
    public SocksDto addSocks(@RequestBody SocksDto socksDto) {
       return socksFacade.addSock(socksDto);
    }

    @PostMapping("/income")
    public SocksQuantityDto registerIncome(@Valid @RequestBody SocksQuantityDto socksQuantityDto) {
        return  socksFacade.registerIncome(socksQuantityDto);
    }

    @DeleteMapping("/outcome")
    public SocksQuantityDto registerOutcome(@Valid @RequestBody SocksQuantityDto socksQuantityDto) {
        return socksFacade.registerOutcome(socksQuantityDto);

    }
    @DeleteMapping("/")
    public void deleteAll() {
        socksFacade.deleteAll();

    }

    @DeleteMapping("/{id}")
    public SocksDto deleteById(@PathVariable Long id) {
       return socksFacade.deleteById(id);


    }

    @GetMapping("/")
    public List<SocksDto> getAll() {
     return socksFacade.getAll();
    }


    @GetMapping("/filter")
    public List<SocksDto> getAllSocks(@RequestParam (required = false)String color,
                                      @RequestParam (required = false)String operation,
                                      @RequestParam (required = false)Integer cottonPart) {

        return socksFacade.getAllFiltered(operation, color, cottonPart);

    }


    @GetMapping("/{id}")
    public SocksDto getById(@PathVariable Long id) {
      return socksFacade.getSocksById(id);
    }

    @PutMapping("/{id}")
    public ResponseEntity<SocksDto> updateSocks(@PathVariable Long id,
                                                @Valid
                                                @RequestBody SocksDto socksDto) {

        SocksDto updateSocks = socksService.updateSocks(id, socksDto);
        return new ResponseEntity<>(updateSocks, HttpStatus.OK);

    }

    @PatchMapping("/id")
    public SocksDto partialUpdateSocks(@PathVariable Long id,
                                       @RequestBody SocksDto socksDto){

        return null;
    }
}