package com.example.JB_IOC_PTHB260515_DinhQuangHung.Model;

import jakarta.persistence.*;
import jdk.jshell.Snippet;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import tools.jackson.databind.node.BigIntegerNode;

import java.math.BigInteger;
import java.time.LocalDate;
import java.util.Date;

@Data
@Entity
@Table(name = "buildings")
@AllArgsConstructor
@NoArgsConstructor
public class Building {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(length = 100, nullable = false, unique = true)
    private String building_name;

    @Column(nullable = false)
    private Double building_area;

    @Column(length = 10,nullable = false)
    private String area_unit;

    @Column(nullable = false)
    private LocalDate start_date;

    @Column(nullable = false)
    private Integer time;

    @Column(length = 10,nullable = false)
    private String time_unit;

    @Column(length = 255, nullable = false)
    private String design;

    @Column(length = 255, nullable = false)
    private String content;

    @Column
    private Integer status;

}
