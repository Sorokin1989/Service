package com.example.app.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Объект частично обновленных носков")
public class SocksPatchDto {

    @Schema(description = "Цвет носка частично обновленного", example = "red")
//    @NotBlank(message = "Цвет не может быть пустым")
    private String color;

    @Schema(description = "Доля хлопка",example = "50",minimum = "0",maximum = "100")
    @Min(0) @Max(100)
    private Integer cottonPart;
}