package com.example.JB_IOC_PTHB260515_DinhQuangHung.Service;

import com.example.JB_IOC_PTHB260515_DinhQuangHung.DTO.BuildingCreateDTO;
import com.example.JB_IOC_PTHB260515_DinhQuangHung.DTO.BuildingResponseDTO;
import com.example.JB_IOC_PTHB260515_DinhQuangHung.DTO.BuildingUpdateDTO;
import com.example.JB_IOC_PTHB260515_DinhQuangHung.Exception.BuildingStatus;
import com.example.JB_IOC_PTHB260515_DinhQuangHung.Exception.DuplicateResourceException;
import com.example.JB_IOC_PTHB260515_DinhQuangHung.Exception.ResourceNotFound;
import com.example.JB_IOC_PTHB260515_DinhQuangHung.Model.Building;
import com.example.JB_IOC_PTHB260515_DinhQuangHung.Repository.BuildingRepo;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BuildingService {
    @Autowired
    private BuildingRepo buildingRepo;

    @Autowired
    private CloudinaryService cloudinaryService;

    @Autowired
    private ModelMapper mapper;

    public Page<BuildingResponseDTO> findAll(int page, int size, String sortBy, String sortDir) {
        Sort sort = sortDir.equalsIgnoreCase(Sort.Direction.ASC.name()) ?
                Sort.by(sortBy).ascending() : Sort.by(sortBy).descending();

        Pageable pageable = PageRequest.of(page, size, sort);

        Page<Building>  buildingPage = buildingRepo.findAll(pageable);

        return buildingPage.map(building -> mapper.map(building, BuildingResponseDTO.class));
    }

    public BuildingResponseDTO save(BuildingCreateDTO  dto) {
        if(buildingRepo.existsBuildingBybuilding_name(dto.getBuilding_name())) {
            throw new DuplicateResourceException("Building with name" +dto.getBuilding_name() + " already exists");
        }
        if(dto.getStatus()==null) {dto.setStatus(1);}
        if(dto.getImage()==null || dto.getImage().isEmpty() || (dto.getDesign()==null || dto.getDesign().isBlank())) {
            throw new IllegalArgumentException("Design cannot be empty");
        }
        Building building = mapper.map(dto, Building.class);
        if(dto.getImage() != null && !dto.getImage().isEmpty()) {
            String url=cloudinaryService.uploadImage(dto.getImage(),"Building_Design");
            building.setDesign(url);
        }
        buildingRepo.save(building);
        return mapper.map(building, BuildingResponseDTO.class);
    }

    public BuildingResponseDTO update(Long id, BuildingUpdateDTO dto) {
        Building building = buildingRepo.findById(id).orElseThrow(()->new ResourceNotFound("Building with id " + id+" not found"));
        if(buildingRepo.existsByBuilding_nameAndId(dto.getBuilding_name(),id)) {
            throw new DuplicateResourceException("Building already exists");
        }
        String existingDesign=building.getDesign();

        if(dto.getStatus()==null) {dto.setStatus(1);}

        mapper.map(dto, building);

        if(dto.getImage() != null && !dto.getImage().isEmpty()) {
            String url=cloudinaryService.uploadImage(dto.getImage(),"Building_Design");
            building.setDesign(url);
        }else if(dto.getDesign()!=null && !dto.getDesign().isBlank()) {
            building.setDesign(dto.getDesign());
        }else building.setDesign(existingDesign);
        buildingRepo.save(building);
        return mapper.map(building, BuildingResponseDTO.class);
    }

    public BuildingResponseDTO updateStaus(Long id,Integer status) {
        Building building = buildingRepo.findById(id).orElseThrow(()->new ResourceNotFound("Building with id " + id+" not found"));
        if(building.getStatus()==2){
            throw new BuildingStatus("Cannot update building status that its value is 2");
        }
        if(status==null || (status!=0 && status!=1 && status!=2) ) {
            throw new BuildingStatus("Invalid status value");
        }
        building.setStatus(status);
        buildingRepo.save(building);
        return mapper.map(building, BuildingResponseDTO.class);
    }

    public List<BuildingResponseDTO> search(Integer status,String building_name) {
        return buildingRepo.searchBuilding(building_name,status).stream().map(Building->mapper.map(Building,BuildingResponseDTO.class)).toList();
    }
}
