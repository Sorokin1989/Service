package com.example.app.service;

import com.example.app.dto.SocksDto;
import com.example.app.dto.SocksPatchDto;
import com.example.app.dto.SocksQuantityDto;
import com.example.app.entity.Socks;
import com.example.app.entity.Warehouse;
import com.example.app.exception.EntityNotFoundException;
import com.example.app.repository.SocksRepository;
import com.example.app.repository.WarehouseRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

@SpringBootTest
@ActiveProfiles("test")
public class SocksServiceTest {


    @Autowired
    private SocksService socksService;

    @Autowired
    private SocksRepository socksRepository;


    @Autowired
    private WarehouseRepository warehouseRepository;

    @BeforeEach
    void setUp() {
        warehouseRepository.deleteAll();
        socksRepository.deleteAll();
    }

//    public SocksDto addSock(SocksDto socksDto) {
//
//        Socks createSocks = socksMapper.socksDtoToSocks(socksDto);
//        socksRepository.save(createSocks);
//        return socksMapper.socksToSocksDto(createSocks);
//
//    }

    @Test
    void shouldAddSocks() {

        SocksDto socksDto = new SocksDto("green", 50);

        socksService.addSock(socksDto);

        List<Socks> findSocks = socksRepository.findAll();

        assertThat(findSocks).hasSize(1);
        assertThat(findSocks.getFirst().getId()).isNotNull();
        assertThat(findSocks.getFirst().getColor()).isEqualTo("green");
        assertThat(findSocks.getFirst().getCottonPart()).isEqualTo(50);
    }

//     public SocksDto getSocksById(Long id) {
//        if (id == null || id <= 0) {
//            throw new IllegalArgumentException("Такой ID некорректный");
//        }
//        Socks findSocks = socksRepository.findById(id)
//                .orElseThrow(() -> new EntityNotFoundException("Носки с ID " + id + " не найдены"));
//        return socksMapper.socksToSocksDto(findSocks);
//    }

    @Test
    void shouldGetSocksByIdWhenIdExists() {

        Socks socks = Socks.builder().color("green").cottonPart(50).build();
        Socks saveSocks = socksRepository.save(socks);

        Long id = saveSocks.getId();
        SocksDto result = socksService.getSocksById(id);

        assertThat(result).isNotNull();
        assertThat(result.getColor()).isEqualTo("green");
        assertThat(result.getCottonPart()).isEqualTo(50);
        assertThat(result.getId()).isEqualTo(id);
    }

    @Test
    void shouldGetSocksByIdWhenIdNotExists() {

        Socks socks = Socks.builder().color("green").cottonPart(50).build();
        socksRepository.save(socks);

        assertThatThrownBy(() -> socksService.getSocksById(999L)).
                isInstanceOf(EntityNotFoundException.class).
                hasMessageContaining("Носки с ID " + 999L + " не найдены");
    }

    @Test
    void shouldThrowExceptionWhenIdIsNull() {

        assertThatThrownBy(() -> socksService.getSocksById(null)).

                isInstanceOf(IllegalArgumentException.class).
                hasMessageContaining("Такой ID некорректный");
    }

    @Test
    void shouldThrowExceptionWhenIdIsNegative() {

        assertThatThrownBy(() -> socksService.getSocksById(-1L)).
                isInstanceOf(IllegalArgumentException.class).
                hasMessageContaining("Такой ID некорректный");
    }

//    public List<SocksQuantityDto> getAllSocks() {
//
//        List<Warehouse> warehouses = warehouseRepository.findAllWithSocks();
//
//        return socksMapper.warehouseListToSocksQuantityDtoList(warehouses);
//    }

    @Test
    void shouldGetAllSocks() {


        Socks socks = Socks.builder().color("green").cottonPart(50).build();
        Socks socks1 = Socks.builder().color("red").cottonPart(70).build();

        Warehouse warehouse = Warehouse.builder().socks(socks).quantity(50).build();
        Warehouse warehouse1 = Warehouse.builder().socks(socks1).quantity(90).build();

        socksRepository.save(socks);
        socksRepository.save(socks1);

        warehouseRepository.save(warehouse);
        warehouseRepository.save(warehouse1);


        List<SocksQuantityDto> expected = List.of(
                new SocksQuantityDto(socks.getColor(), socks.getCottonPart(), warehouse.getQuantity()),
                new SocksQuantityDto(socks1.getColor(), socks1.getCottonPart(), warehouse1.getQuantity()));


        List<SocksQuantityDto> result = socksService.getAllSocks();

        assertThat(result).isNotNull();
        assertThat(result).isNotEmpty();
        assertThat(result).isEqualTo(expected);
    }

//     public void deleteAll() {
//        socksRepository.deleteAll();
//    }

    @Test
    void shouldDeleteAllSocks() {

        Socks socks = Socks.builder().color("green").cottonPart(50).build();
        Socks socks1 = Socks.builder().color("red").cottonPart(70).build();
        Socks socks2 = Socks.builder().color("blue").cottonPart(70).build();

        socksRepository.save(socks);
        socksRepository.save(socks1);
        socksRepository.save(socks2);

        socksService.deleteAll();

        assertThat(socksRepository.findAll()).isEmpty();

    }

    // public SocksDto updateSocks(Long id, SocksDto socksDto) {
    //
    //        Socks findSocks = socksRepository.findById(id).orElseThrow(() -> new EntityNotFoundException
    //        ("Нет такого элемента"));
    //
    //        boolean hasUpdates = false;
    //
    //        if (socksDto.getColor() != null && !socksDto.getColor().isBlank()) {
    //            findSocks.setColor(socksDto.getColor());
    //            hasUpdates = true;
    //        }
    //        if (socksDto.getCottonPart() != null) {
    //            findSocks.setCottonPart(socksDto.getCottonPart());
    //            hasUpdates = true;
    //        }
    //
    //        if (!hasUpdates) {
    //            throw new IllegalArgumentException("Не было изменений для обновления.");
    //        }
    //        socksRepository.save(findSocks);
    //
    //        SocksDto updateSocks = socksMapper.socksToSocksDto(findSocks);
    //        return updateSocks;
    //    }

    @Test
    void shouldThrowExceptionWhenSocksNotFoundForUpdate() {

        SocksPatchDto socksPatchDto = new SocksPatchDto("red", 30);

        assertThatThrownBy(() -> socksService.partialUpdateSocks(999L, socksPatchDto)).
                isInstanceOf(EntityNotFoundException.class).
                hasMessageContaining("Нет такого элемента");
    }

    @Test
    void shouldUpdateSocksAllSuccessfully() {

        Socks socks = Socks.builder().color("green").cottonPart(50).build();
        Socks savedSocks = socksRepository.save(socks);
        SocksDto updateDto = new SocksDto("red", 90);

        SocksDto result = socksService.putSocks(savedSocks.getId(), updateDto);

        assertThat(result).isNotNull();
        assertThat(result.getId()).isEqualTo(savedSocks.getId());
        assertThat(result.getColor()).isEqualTo(updateDto.getColor());
        assertThat(result.getCottonPart()).isEqualTo(updateDto.getCottonPart());

        Socks updateSocks = socksRepository.findById(savedSocks.getId()).orElseThrow();

        assertThat(updateSocks).isNotNull();
        assertThat(updateSocks.getColor()).isEqualTo(updateDto.getColor());
        assertThat(updateSocks.getCottonPart()).isEqualTo(updateDto.getCottonPart());
    }

    @Test
    void shouldUpdateSocksColor() {
        Socks socks = Socks.builder().color("green").cottonPart(50).build();
        Socks savedSocks = socksRepository.save(socks);

        SocksPatchDto updatePatchDto = new SocksPatchDto("red", 50);

        SocksPatchDto result = socksService.partialUpdateSocks(savedSocks.getId(), updatePatchDto);

        assertThat(result).isNotNull();
        assertThat(result.getColor()).isEqualTo(updatePatchDto.getColor());
        assertThat(result.getCottonPart()).isEqualTo(updatePatchDto.getCottonPart());

        Socks updateSocks = socksRepository.findById(savedSocks.getId()).orElseThrow();

        assertThat(updateSocks).isNotNull();
        assertThat(updateSocks.getColor()).isEqualTo(updatePatchDto.getColor());
        assertThat(updateSocks.getCottonPart()).isEqualTo(updatePatchDto.getCottonPart());

    }


    @Test
    void shouldUpdateSocksCottonPart() {
        Socks socks = Socks.builder().color("green").cottonPart(50).build();
        Socks savedSocks = socksRepository.save(socks);

        SocksPatchDto updatePatchDto = new SocksPatchDto("green", 100);

        SocksPatchDto result = socksService.partialUpdateSocks(savedSocks.getId(), updatePatchDto);

        assertThat(result).isNotNull();
        assertThat(result.getCottonPart()).isEqualTo(updatePatchDto.getCottonPart());
        assertThat(result.getColor()).isEqualTo(updatePatchDto.getColor());

        Socks updateSocks = socksRepository.findById(savedSocks.getId()).orElseThrow();

        assertThat(updateSocks).isNotNull();
        assertThat(updateSocks.getCottonPart()).isEqualTo(updatePatchDto.getCottonPart());
        assertThat(updateSocks.getCottonPart()).isEqualTo(updatePatchDto.getCottonPart());

    }

    @Test
    void shouldThrowExceptionWhenNoChangesDetected() {
        Socks socks = Socks.builder().color("green").cottonPart(50).build();
        Socks savedSocks = socksRepository.save(socks);

        SocksPatchDto updatePatchDto = new SocksPatchDto("green", 50);

        assertThatThrownBy(() ->
                socksService.partialUpdateSocks(savedSocks.getId(), updatePatchDto)).
                isInstanceOf(IllegalArgumentException.class).
                hasMessageContaining("Не было изменений для обновления.");
    }

//     public SocksDto deleteById(Long id) {
//        Socks deleteSocks = socksRepository.findById(id)
//                .orElseThrow(() -> new EntityNotFoundException("Элемента нет в базе данных."));
//        warehouseRepository.deleteById(id);
//        socksRepository.delete(deleteSocks);
//        return socksMapper.socksToSocksDto(deleteSocks);
//
//    }

    @Test
    void shouldThrowExceptionWhenSocksNotFoundForDelete() {
        Long id = 999L;

        assertThatThrownBy(() ->
                socksService.getSocksById(id)).
                isInstanceOf(EntityNotFoundException.class).
                hasMessageContaining("Носки с ID " + id + " не найдены");
    }

    @Test
    void shouldSocksDeleteById() {

        Socks socks = Socks.builder().color("green").cottonPart(50).build();
        Socks savedSocks = socksRepository.save(socks);

        Socks findSocks = socksRepository.findById(savedSocks.getId()).orElseThrow();


        SocksDto deleteSocks = socksService.deleteById(findSocks.getId());

        assertThat(findSocks).isNotNull();
        assertThat(deleteSocks.getId()).isEqualTo(findSocks.getId());
        assertThat(deleteSocks.getColor()).isEqualTo(findSocks.getColor());
        assertThat(deleteSocks.getCottonPart()).isEqualTo(findSocks.getCottonPart());


        assertThat(socksRepository.findById(savedSocks.getId()).isEmpty());
    }

// public Socks findOrCreate(String color, Integer cottonPart) {
//
//        return socksRepository.findByColorAndCottonPart(color, cottonPart).
//                orElseGet(() ->
//                {
//                    Socks socks = new Socks();
//                    socks.setColor(color);
//                    socks.setCottonPart(cottonPart);
//                    return socksRepository.save(socks);
//                });
//
//    }

    @Test
    void shouldFindExistingSocks() {
        Socks socks = Socks.builder().color("green").cottonPart(50).build();
        Socks savedSocks = socksRepository.save(socks);

        Socks findSocks = socksService.findOrCreate(savedSocks.getColor(), savedSocks.getCottonPart());


        assertThat(findSocks).isNotNull();
        assertThat(findSocks.getId()).isEqualTo(savedSocks.getId());
        assertThat(findSocks.getColor()).isEqualTo(savedSocks.getColor());
        assertThat(findSocks.getCottonPart()).isEqualTo(savedSocks.getCottonPart());

    }

    @Test
    void shouldCreateNewSocksWhenNotFound() {

        String color = "red";
        int cottonPart = 50;

        Socks createSocks = socksService.findOrCreate(color, cottonPart);

        assertThat(createSocks).isNotNull();
        assertThat(createSocks.getColor()).isEqualTo(color);
        assertThat(createSocks.getCottonPart()).isEqualTo(cottonPart);

        Socks findSocks = socksRepository.findById(createSocks.getId()).orElseThrow();

        assertThat(findSocks).isNotNull();
        assertThat(findSocks.getId()).isEqualTo(createSocks.getId());
        assertThat(findSocks.getColor()).isEqualTo(color);
        assertThat(findSocks.getCottonPart()).isEqualTo(cottonPart);
    }

//       public Socks findSocks(String color, Integer cottonPart) {
//        return socksRepository.findByColorAndCottonPart(color, cottonPart).
//                orElseThrow(() -> new EntityNotFoundException("Такие носки не найдены!"));
//    }

    @Test
    void shouldFindSocksByColorAndCottonPart() {
        Socks socks = Socks.builder().color("green").cottonPart(50).build();
        Socks savedSocks = socksRepository.save(socks);


        Socks findSocks = socksService.findSocks(savedSocks.getColor(), savedSocks.getCottonPart());

        assertThat(findSocks).isNotNull();
        assertThat(findSocks.getId()).isEqualTo(savedSocks.getId());
        assertThat(findSocks.getColor()).isEqualTo(savedSocks.getColor());
        assertThat(findSocks.getCottonPart()).isEqualTo(savedSocks.getCottonPart());
    }

    @Test
    void shouldThrowExceptionWhenSocksNotFound() {
        String color = "red";
        int cottonPart = 50;

        assertThatThrownBy(() ->
                socksService.findSocks(color, cottonPart)).
                isInstanceOf(EntityNotFoundException.class).
                hasMessageContaining("Такие носки не найдены!");

    }

}
