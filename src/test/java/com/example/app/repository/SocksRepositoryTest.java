package com.example.app.repository;

import com.example.app.dto.SocksQuantityDto;
import com.example.app.entity.Socks;
import com.example.app.entity.Warehouse;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.test.context.ActiveProfiles;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
@ActiveProfiles("test")
class SocksRepositoryTest {

    // @Query("SELECT NEW com.example.app.dto.SocksQuantityDto(" +
    //            "   w.socks.color, " +
    //            "   w.socks.cottonPart, " +
    //            "   w.quantity" +
    //            ") " +
    //            "FROM Warehouse w " +
    //            "WHERE (:color IS NULL OR w.socks.color = :color) " +
    //            "AND (" +
    //            "   (:operation = 'moreThan' AND w.socks.cottonPart > :cottonPart) " +
    //            "   OR (:operation = 'lessThan' AND w.socks.cottonPart < :cottonPart) " +
    //            "   OR (:operation = 'equal' AND w.socks.cottonPart = :cottonPart) " +
    //            "   OR (:operation IS NULL AND :cottonPart IS NULL) " +
    //            ")")
    //    List<SocksQuantityDto> findByFilter(@Param("color") String color,
    //                                        @Param("operation") String operation,
    //                                        @Param("cottonPart") Integer cottonPart);


    @Autowired
    private SocksRepository socksRepository;

    @Autowired
    private WarehouseRepository warehouseRepository;

    private List<Socks> createSocks;


    @BeforeEach
    void setUp() {
       createSocks= createTestData();
    }

    @AfterEach
    void clear(){
        warehouseRepository.deleteAll();
        socksRepository.deleteAll();
        createSocks.clear();
    }

    private List<Socks> createTestData() {
        Socks socks1 = Socks.builder().color("brown").cottonPart(30).build();
        Socks socks2 = Socks.builder().color("green").cottonPart(40).build();
        Socks socks3 = Socks.builder().color("red").cottonPart(50).build();
        Socks socks4 = Socks.builder().color("blue").cottonPart(70).build();
        Socks socks5 = Socks.builder().color("black").cottonPart(90).build();

        List<Socks> createSocks = List.of(socks1, socks2, socks3, socks4, socks5);

       List<Socks> socks= socksRepository.saveAll(createSocks);

        Warehouse warehouse1 = Warehouse.builder().socks(socks1).quantity(70).build();
        Warehouse warehouse2 = Warehouse.builder().socks(socks2).quantity(50).build();
        Warehouse warehouse3 = Warehouse.builder().socks(socks3).quantity(50).build();
        Warehouse warehouse4 = Warehouse.builder().socks(socks4).quantity(70).build();
        Warehouse warehouse5 = Warehouse.builder().socks(socks5).quantity(90).build();

        List<Warehouse> warehouseList = List.of(warehouse1, warehouse2, warehouse3, warehouse4, warehouse5);

        warehouseRepository.saveAll(warehouseList);
        return socks;
    }

    private SocksQuantityDto toDto(Socks socks,Map<Long,Integer> quantityMap) {
//        Map<Long,Integer> quantityMap = getQuantityMap();
        return new SocksQuantityDto(socks.getColor(), socks.getCottonPart(), quantityMap.get(socks.getId()));
    }

    private Map<Long,Integer> getQuantityMap() {
        return warehouseRepository.findAll().stream().
                collect(Collectors.toMap(warehouse -> warehouse.getSocks().getId(),
                        Warehouse::getQuantity));
    }

    @Test
    void shouldFindByCottonPartMoreThanWhenColorNull() {


        Map<Long,Integer> quantityMap=getQuantityMap();

        List<SocksQuantityDto> expected = createSocks.stream().
                filter(socks -> socks.getCottonPart() > 50).
                map(socks -> toDto(socks,quantityMap)).toList();

        List<SocksQuantityDto> filterSocks = socksRepository.
                findByFilter(null, "moreThan", 50);

        assertThat(filterSocks).containsExactlyInAnyOrderElementsOf(expected);
    }

    @Test
    void shouldFindByCottonPartLessThanWhenColorNull() {

        Map<Long,Integer> quantityMap=getQuantityMap();

        List<SocksQuantityDto> expected = createSocks.stream().filter(socks -> socks.getCottonPart() < 50).
        map(socks -> toDto(socks,quantityMap)).toList();

        List<SocksQuantityDto> filterSocks = socksRepository.
                findByFilter(null, "lessThan", 50);

       assertThat(filterSocks).containsExactlyInAnyOrderElementsOf(expected);

    }

    @Test
    void shouldFindByCottonPartEqualWhenColorNull() {

        Map<Long,Integer> quantityMap=getQuantityMap();

        List<SocksQuantityDto> expected = createSocks.stream().filter(socks -> socks.getCottonPart() == 50).
                map(socks -> toDto(socks,quantityMap)).toList();

        List<SocksQuantityDto> filterSocks = socksRepository.
                findByFilter(null, "equal", 50);

       assertThat(filterSocks).containsExactlyInAnyOrderElementsOf(expected);
    }

    @Test
    void shouldFindByCottonPartNullAndColorNull() {

        Map<Long,Integer> quantityMap=getQuantityMap();

        List<SocksQuantityDto> expected = createSocks.stream().map(socks -> toDto(socks,quantityMap)).toList();

        List<SocksQuantityDto> filterSocks = socksRepository.
                findByFilter(null, null, null);

        assertThat(filterSocks).containsExactlyInAnyOrderElementsOf(expected);

    }


    @Test
    void shouldFindByColorWhenCottonPartNull() {

        Map<Long,Integer> quantityMap=getQuantityMap();

        List<SocksQuantityDto> expected = createSocks.stream().
                filter(socks -> "red".equals(socks.getColor())).
                map(socks -> toDto(socks,quantityMap)).toList();

        List<SocksQuantityDto> filterSocks = socksRepository.findByFilter("red", null, null);

        assertThat(filterSocks).containsExactlyInAnyOrderElementsOf(expected);

    }

    @Test
    void shouldFindByColorWhenCottonPartMoreThan() {

        Map<Long,Integer> quantityMap=getQuantityMap();

        List<SocksQuantityDto> expected = createSocks.stream().filter(socks -> "red".equals(socks.getColor()) && socks.getCottonPart() > 50).
                map(socks -> toDto(socks,quantityMap)).toList();

        List<SocksQuantityDto> filterSocks = socksRepository.findByFilter("red", "moreThan", 50);

        assertThat(filterSocks).containsExactlyInAnyOrderElementsOf(expected);
    }

    @Test
    void shouldFindByColorWhenCottonPartLessThan() {

        Map<Long,Integer> quantityMap=getQuantityMap();

        List<SocksQuantityDto> expected = createSocks.stream().
                filter(socks -> "red".equals(socks.getColor()) && socks.getCottonPart() < 50).
                map(socks -> toDto(socks,quantityMap)).toList();

        List<SocksQuantityDto> filterSocks = socksRepository.findByFilter("red", "lessThan", 50);

        assertThat(filterSocks).containsExactlyInAnyOrderElementsOf(expected);
    }

    @Test
    void shouldFindByColorWhenCottonPartEqual() {

        Map<Long,Integer> quantityMap=getQuantityMap();

        List<SocksQuantityDto> expected = createSocks.stream().filter(socks -> "red".equals(socks.getColor()) && socks.getCottonPart() == 50).
                map(socks -> toDto(socks,quantityMap)).toList();

        List<SocksQuantityDto> filterSocks = socksRepository.findByFilter("red", "equal", 50);

        assertThat(filterSocks).containsExactlyInAnyOrderElementsOf(expected);

    }
}