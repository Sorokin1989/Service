package com.example.app.controller;

import com.example.app.dto.SocksCreateDto;
import com.example.app.dto.SocksDto;
import com.example.app.dto.SocksPatchDto;
import com.example.app.dto.SocksQuantityDto;
import com.example.app.enums.CompareOperation;
import com.example.app.facade.SocksFacade;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "Socks", description = "Контроллер для работы с носками")
@RestController
@RequiredArgsConstructor
@RequestMapping("/socks")
public class SocksController {


    private final SocksFacade socksFacade;

//    @Autowired
//    public SocksController(SocksFacade socksFacade) {
//        this.socksFacade = socksFacade;
//    }

    @ApiResponses(value = {
            @ApiResponse(responseCode = "200",
                    description = "Success",
                    content = @Content(schema = @Schema(implementation = SocksCreateDto.class))
            ),
            @ApiResponse(responseCode = "400",
                    description = "Bad Request",
                    content = @Content
            )
    })
    @Operation(summary = "Добавить носки", description = "Добавляет носки в базу данных")
    @PostMapping("/")
    public SocksCreateDto addSocks(@RequestBody SocksDto socksDto) {
        return socksFacade.addSock(socksDto);
    }


    @ApiResponses(value = {
            @ApiResponse(responseCode = "200",
                    description = "Success",
                    content = @Content(schema = @Schema(implementation = SocksQuantityDto.class))
            ),
            @ApiResponse(responseCode = "400",
                    description = "Bad Request",
                    content = @Content
            )
    })
    @Operation(summary = "Добавить носки + количество", description = "Добавляет носки в базу данных,увеличивает количество")
    @PostMapping("/income")
    public SocksQuantityDto registerIncome(@Valid @RequestBody SocksQuantityDto socksQuantityDto) {
        return socksFacade.registerIncome(socksQuantityDto);
    }


    @ApiResponses(value = {
            @ApiResponse(responseCode = "200",
                    description = "Success",
                    content = @Content(schema = @Schema(implementation = SocksQuantityDto.class))
            ),
            @ApiResponse(responseCode = "400",
                    description = "Bad Request",
                    content = @Content)
    })

    @Operation(summary = "Уменьшить количество носков", description = "Уменьшает количество носков определенного цвета и размера")
    @DeleteMapping("/outcome")
    public SocksQuantityDto registerOutcome(@Valid @RequestBody SocksQuantityDto socksQuantityDto) {
        return socksFacade.registerOutcome(socksQuantityDto);

    }

    @ApiResponses(value = {
            @ApiResponse(responseCode = "200",
                    description = "Success",
                    content = @Content
            ),
            @ApiResponse(responseCode = "400",
                    description = "Bad Request",
                    content = @Content)
    })
    @Operation(summary = "Удалить всё", description = "Удаляет все носки")
    @DeleteMapping("/")
    public void deleteAll() {
        socksFacade.deleteAll();

    }

    @ApiResponses(value = {
            @ApiResponse(responseCode = "200",
                    description = "Success",
                    content = @Content(schema = @Schema(implementation = SocksDto.class))
            ),
            @ApiResponse(responseCode = "404",
                    description = "Not found",
                    content = @Content),
            @ApiResponse(responseCode = "400",
                    description = "Bad request",
                    content = @Content
            )
    })
    @Operation(summary = "Удалить по id", description = "Удаляет носки по id")
    @DeleteMapping("/{id}")
    public SocksDto deleteById(@PathVariable Long id) {
        return socksFacade.deleteById(id);


    }

    @ApiResponses(value = {
            @ApiResponse(responseCode = "200",
                    description = "Success",
                    content = @Content(schema = @Schema(implementation = SocksQuantityDto.class))
            ),
            @ApiResponse(responseCode = "404",
                    description = "Not Found",
                    content = @Content
            )
    })
    @Operation(summary = "Получить все носки", description = "Возвращает все носки")
    @GetMapping("/")
    public List<SocksQuantityDto> getAll() {
        return socksFacade.getAll();
    }


    @ApiResponses(value = {
            @ApiResponse(responseCode = "200",
                    description = "Success",
                    content = @Content(schema = @Schema(implementation = SocksQuantityDto.class))
            ),
            @ApiResponse(responseCode = "400",
                    description = "Bad request",
                    content = @Content
            )
    })
    @Operation(summary = "Получить носки по параметрам", description = "Возвращает носки по параметрам")
    @GetMapping("/filter")
    public List<SocksQuantityDto> getFilterSocks(
            @Parameter(description = "Цвет носка", example = "red")
            @RequestParam(required = false) String color,

            @Parameter(description = "Операция сравнения: MORE_THAN, LESS_THAN, EQUAL")
            @RequestParam(required = false) CompareOperation operation,

            @Parameter(description = "Доля хлопка", example = "50")
            @RequestParam(required = false) Integer cottonPart) {

        return socksFacade.getAllFiltered(operation, color, cottonPart);

    }


    @ApiResponses(value = {
            @ApiResponse(responseCode = "200",
                    description = "Success",
                    content = @Content(schema = @Schema(implementation = SocksDto.class))
            ),
            @ApiResponse(responseCode = "404",
                    description = "Not found",
                    content = @Content
            ),
            @ApiResponse(responseCode = "400",
                    description = "Bad request",
                    content = @Content)
    })
    @Operation(summary = "Получить носки по id", description = "Возвращает носки по id")
    @GetMapping("/{id}")
    public SocksDto getById(@Parameter(description = "id носка для поиска") @PathVariable Long id) {
        return socksFacade.getSocksById(id);
    }


    @ApiResponses(value = {
            @ApiResponse(responseCode = "200",
                    description = "Success",
                    content = @Content(schema = @Schema(implementation = SocksDto.class))
            ),
            @ApiResponse(responseCode = "404",
                    description = "Not found"),
            @ApiResponse(responseCode = "400",
                    description = "Bad request",
                    content = @Content)
    })
    @Operation(summary = "Обновить полностью данные о носках", description = "Полностью обновляет данные о носках по id")
    @PutMapping("/{id}")
    public SocksDto updateSocks(@PathVariable Long id,
                                @Valid
                                @RequestBody SocksDto socksDto) {

        return socksFacade.updateSocksFull(id, socksDto);


    }

    @ApiResponses(value = {
            @ApiResponse(responseCode = "200",
                    description = "Success",
                    content = @Content(schema = @Schema(implementation = SocksPatchDto.class))
            ),
            @ApiResponse(responseCode = "400",
                    description = "Bad request",
                    content = @Content)
    })
    @Operation(summary = "Частично обновить запись о носках", description = "Частичное обновление записи о носках по id")
    @PatchMapping("/{id}")
    public SocksPatchDto partialUpdateSocks(@PathVariable Long id,
                                            @Valid
                                            @RequestBody SocksPatchDto socksPatchDto) {

        return socksFacade.patchSocks(id, socksPatchDto);


    }
}