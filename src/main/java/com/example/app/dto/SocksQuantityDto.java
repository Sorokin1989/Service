package com.example.app.dto;


import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@ToString
@EqualsAndHashCode
@Schema(description = "Объект носков с количеством")
public class SocksQuantityDto {

    @Schema(description = "Цвет носка", example = "red")
    @NotBlank(message = "Цвет носков отсутствует")
    private String color;

    @Schema(description = "Доля хлопка", example = "50", minimum = "0", maximum = "100")
    @NotNull(message = "Не корректная доля хлопка")
    @Min(value = 0, message = "Доля хлопка не может быть меньше 0")
    @Max(value = 100, message = "Доля хлопка не может превышать значение больше чем 100")
    private Integer cottonPart;


    @Schema(description = "Количество носков", example = "100", minimum = "1")
    @NotNull(message = "Количество должно присутствовать")
    @Min(value = 1)
    private Integer quantity;


}
