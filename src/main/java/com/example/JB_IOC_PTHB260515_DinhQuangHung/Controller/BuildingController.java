package com.example.JB_IOC_PTHB260515_DinhQuangHung.Controller;


import com.cloudinary.Api;
import com.example.JB_IOC_PTHB260515_DinhQuangHung.ApiResponse;
import com.example.JB_IOC_PTHB260515_DinhQuangHung.DTO.BuildingCreateDTO;
import com.example.JB_IOC_PTHB260515_DinhQuangHung.DTO.BuildingResponseDTO;
import com.example.JB_IOC_PTHB260515_DinhQuangHung.Model.Building;
import com.example.JB_IOC_PTHB260515_DinhQuangHung.Service.BuildingService;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/buildings")
@Slf4j
public class BuildingController {
    @Autowired
    private BuildingService buildingService;

    @GetMapping
    public ResponseEntity<ApiResponse<Page<BuildingResponseDTO>>> getBuildings(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size,
            @RequestParam(defaultValue = "id") String sortBy,
            @RequestParam(defaultValue = "ASC") String direction
    ) {
        log.info("Getting Buildings");
        Page<BuildingResponseDTO> pages=buildingService.findAll(page, size, sortBy, direction);
        return ResponseEntity.status(HttpStatus.OK).body(new ApiResponse<>(true,"DONE",pages,null,HttpStatus.OK.value()));
    }

    @PostMapping(consumes = {"multipart/form-data"} )
    public ResponseEntity<ApiResponse<BuildingResponseDTO>> save(@Valid @ModelAttribute BuildingCreateDTO dto){
        log.info("Saving Building");
        BuildingResponseDTO responseDTO=buildingService.save(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(new ApiResponse<>(true,"DONE",responseDTO,null,HttpStatus.CREATED.value()));
    }

    @PutMapping(value = "/{id}",consumes = {"multipart/form-data"})
    public ResponseEntity<ApiResponse<BuildingResponseDTO>> update(@PathVariable Long id,@Valid @ModelAttribute BuildingCreateDTO dto){
        log.info("Updating Building");
        BuildingResponseDTO responseDTO=buildingService.update(id,dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(new ApiResponse<>(true,"DONE",responseDTO,null,HttpStatus.OK.value()));
    }

    @PatchMapping("/{id}/{status}")
    public ResponseEntity<ApiResponse<BuildingResponseDTO>> patch(@PathVariable Long id,@PathVariable Integer status){
        log.info("Patching Building");
        BuildingResponseDTO responseDTO=buildingService.updateStaus(id);
        return ResponseEntity.status(HttpStatus.CREATED).body(new ApiResponse<>(true,"DONE",responseDTO,null,HttpStatus.OK.value()));
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<BuildingResponseDTO>>> search(@RequestParam(required = false) String building_name,
                                                                         @RequestParam(required = false)Integer status){
        log.info("Searching Buildings");
        List<BuildingResponseDTO> mang=buildingService.search(status,building_name);
        return ResponseEntity.status(HttpStatus.OK).body(new ApiResponse<>(true,"DONE",mang,null,HttpStatus.OK.value()));
    }
}
