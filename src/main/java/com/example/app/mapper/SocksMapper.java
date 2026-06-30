package com.example.app.mapper;

import com.example.app.dto.SocksDto;
import com.example.app.entity.Socks;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface SocksMapper {

    @Mapping(target = "id", ignore = true)
    Socks socksDtoToSocks(SocksDto socksDto);


    SocksDto socksToSocksDto(Socks socks);

    List<SocksDto>socksListToListOfSocksDTO(List <Socks> list);

}
