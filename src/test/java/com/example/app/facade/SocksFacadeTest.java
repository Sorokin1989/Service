package com.example.app.facade;

import com.example.app.dto.SocksQuantityDto;
import com.example.app.enums.CompareOperation;
import com.example.app.service.SocksService;
import com.example.app.service.WarehouseService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;


//public List<SocksQuantityDto> getAllFiltered(CompareOperation operation, String color,
//                                                 Integer cottonPart) {
//        if (color == null && cottonPart == null) {
//            return socksService.getAllSocks();
//        }
//
//        if (color == null && operation != null) {
//            return switch (operation.toString()) {
//                case MORE_THAN_OPERATION, LESS_THAN_OPERATION, EQUAL_OPERATION ->
//                        socksService.findSocksByFilters(null, operation.toString(), cottonPart);
//                default -> throw new IllegalArgumentException("Unexpected value: " + operation);
//            };
//        }
//
//        if (color != null && operation == null && cottonPart == null) {
//            return socksService.findSocksByFilters(color, null, null);
//        }
//
//        return switch (operation.toString()) {
//            case MORE_THAN_OPERATION, LESS_THAN_OPERATION, EQUAL_OPERATION ->
//                    socksService.findSocksByFilters(color, operation.toString(), cottonPart);
//            default -> throw new IllegalArgumentException("Unexpected value: " + operation);
//        };
//
//    }

@ExtendWith(MockitoExtension.class)
class SocksFacadeTest {

    @Mock
    private SocksService socksService;

    @InjectMocks
    private SocksFacade socksFacade;

    @Test
    void returnAllSocksWhenColorAndCottonPartAreNull() {

        List<SocksQuantityDto> socks = List.of(new SocksQuantityDto("red", 90, 100),
                new SocksQuantityDto("blue", 30, 10));

        when(socksService.getAllSocks()).thenReturn(socks);

        List<SocksQuantityDto> result = socksFacade.getAllFiltered(CompareOperation.MORE_THAN, null, null);

        verify(socksService).getAllSocks();
        assertEquals(socks.size(), result.size());
    }

    @Test
    void shouldCallMoreThanWhenOperationIsMoreThan() {
        List<SocksQuantityDto> socks = List.of(new SocksQuantityDto("red", 90, 100),
                new SocksQuantityDto("blue", 30, 10));

        List<SocksQuantityDto> expectedSocks = socks.stream().filter(socksQuantityDto ->
                socksQuantityDto.getCottonPart() > 60).toList();

        when(socksService.findSocksByFilters(null, CompareOperation.MORE_THAN.toString(), 60)).
                thenReturn(expectedSocks);

        List<SocksQuantityDto> result = socksFacade.getAllFiltered(CompareOperation.MORE_THAN, null, 60);

        verify(socksService).findSocksByFilters(null, CompareOperation.MORE_THAN.toString(), 60);
        assertEquals(expectedSocks, result);
    }

    @Test
    void shouldCallLessThanWhenOperationIsLessThan() {

        List<SocksQuantityDto> socks = List.of(new SocksQuantityDto("red", 90, 100),
                new SocksQuantityDto("blue", 30, 10));

        List<SocksQuantityDto> expectedSocks = socks.stream().filter(socksDto ->
                socksDto.getCottonPart() < 60).toList();

        when(socksService.findSocksByFilters(null, CompareOperation.LESS_THAN.toString(), 60)).
                thenReturn(expectedSocks);

        List<SocksQuantityDto> result = socksFacade.getAllFiltered(CompareOperation.LESS_THAN, null, 60);

        verify(socksService).findSocksByFilters(null, CompareOperation.LESS_THAN.toString(), 60);

        assertEquals(expectedSocks, result);
    }

    @Test
    void shouldCallEqualsWhenOperationIsEqual() {

        List<SocksQuantityDto> socks = List.of(new SocksQuantityDto("red", 90, 100),
                new SocksQuantityDto("blue", 30, 10));

        List<SocksQuantityDto> expectedSocks = socks.stream().filter(socksQuantityDto ->
                socksQuantityDto.getCottonPart() == 60).toList();

        when(socksService.findSocksByFilters(null, CompareOperation.EQUAL.toString(), 60)).
                thenReturn(expectedSocks);

        List<SocksQuantityDto> result = socksFacade.getAllFiltered(CompareOperation.EQUAL, null, 60);

        verify(socksService).findSocksByFilters(null, CompareOperation.EQUAL.toString(), 60);
        assertEquals(expectedSocks, result);
    }

    @Test
    void returnAllSocksWhenOperationAndCottonPartAreNull() {

        List<SocksQuantityDto> socks = List.of(new SocksQuantityDto("red", 90, 100),
                new SocksQuantityDto("blue", 30, 10));

        List<SocksQuantityDto> expectedSocks = socks.stream().filter(socksDto -> socksDto.getColor().
                equals("red")).toList();

        when(socksService.findSocksByFilters("red", null, null)).thenReturn(expectedSocks);

        List<SocksQuantityDto> result = socksFacade.getAllFiltered(null, "red", null);

        verify(socksService).findSocksByFilters("red", null, null);
        assertEquals(expectedSocks, result);


    }

    @Test
    void returnAllSocksWhenColorAndOperationAndCottonPartAreNotNull() {


        List<SocksQuantityDto> socks = List.of(new SocksQuantityDto("red", 90, 100),
                new SocksQuantityDto("blue", 30, 10));


        when(socksService.findSocksByFilters("red", CompareOperation.MORE_THAN.toString(), 90)).
                thenReturn(socks);

        List<SocksQuantityDto> result = socksFacade.getAllFiltered(CompareOperation.MORE_THAN, "red", 90);

        verify(socksService).findSocksByFilters("red", CompareOperation.MORE_THAN.toString(), 90);

        assertEquals(socks, result);


    }


}
