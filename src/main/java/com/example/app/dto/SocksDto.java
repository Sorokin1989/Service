package com.example.app.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Объект носка")
public class SocksDto {

    @Schema(description = "Идентификатор уникальный",example = "1")
    private Long id;


    @Schema(description = "Цвет носка",example = "red")
    @NotBlank(message = "Цвет носков отсутствует")
    private String color;


    @Schema(description = "Доля хлопка", example = "50",minimum = "0",maximum = "100")
    @NotNull(message = "Не корректная доля хлопка")
    @Min(value = 0, message = "Доля хлопка не может быть меньше 0")
    @Max(value = 100, message = "Доля хлопка не может превышать значение больше чем 100")
    private Integer cottonPart;

    public SocksDto(String color, Integer cottonPart) {
        this.color = color;
        this.cottonPart = cottonPart;
    }
}
