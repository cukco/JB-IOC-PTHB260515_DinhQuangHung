package com.example.JB_IOC_PTHB260515_DinhQuangHung.DTO;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.web.multipart.MultipartFile;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class BuildingUpdateDTO {
    @NotBlank
    private String building_name;

    @Positive
    @NotNull
    private Double building_area;

    @NotBlank
    private String area_unit;

    @NotNull
    private LocalDate start_date;

    @Positive
    @NotNull
    private Integer time;

    @NotBlank
    private String time_unit;

    private String design;

    @NotBlank
    private String content;

    private Integer status;

    private MultipartFile image;
}
