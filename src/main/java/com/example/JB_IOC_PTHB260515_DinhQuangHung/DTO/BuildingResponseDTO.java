package com.example.JB_IOC_PTHB260515_DinhQuangHung.DTO;

import jakarta.persistence.Column;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class BuildingResponseDTO {
    private Long id;
    private String building_name;
    private Double building_area;
    private String area_unit;
    private LocalDate start_date;
    private Integer time;
    private String time_unit;
    private String design;
    private String content;
    private Integer status;
}
