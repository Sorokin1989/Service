package com.example.app.mapper;

import com.example.app.dto.SocksCreateDto;
import com.example.app.dto.SocksDto;
import com.example.app.dto.SocksPatchDto;
import com.example.app.dto.SocksQuantityDto;
import com.example.app.entity.Socks;
import com.example.app.entity.Warehouse;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface SocksMapper {

    @Mapping(target = "id", ignore = true)
    Socks socksDtoToSocks(SocksDto socksDto);

    @Mapping(target = "id", ignore = true)
    Socks socksDtoQuantityToSocks(SocksQuantityDto socksQuantityDto);


    @Mapping(source = "id", target = "id")
    SocksDto socksToSocksDto(Socks socks);


    SocksPatchDto socksToPatchDto(Socks socks);

    SocksCreateDto socksToSocksCreateDto(Socks socks);


    @Mapping(source = "color", target = "color")
    @Mapping(source = "cottonPart", target = "cottonPart")
    SocksQuantityDto socksToSocksQuantityDto(Socks socks);


    List<SocksDto> socksListToListOfSocksDTO(List<Socks> list);

    List<SocksQuantityDto> socksListToListOfSocksDtoQuantity(List<Socks> list);

    @Mapping(source = "socks.color", target = "color")
    @Mapping(source = "socks.cottonPart", target = "cottonPart")
    @Mapping(source = "quantity", target = "quantity")
    SocksQuantityDto warehouseToSocksQuantityDto(Warehouse warehouse);

    List<SocksQuantityDto> warehouseListToSocksQuantityDtoList(List<Warehouse> list);


}
