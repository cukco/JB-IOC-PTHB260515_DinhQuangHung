package com.example.JB_IOC_PTHB260515_DinhQuangHung.Repository;

import com.example.JB_IOC_PTHB260515_DinhQuangHung.Model.Building;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Repository
public interface BuildingRepo extends JpaRepository<Building,Long> {
    @Query("select count(b)>0 from Building b where b.building_name=:buildingName")
    boolean existsBuildingBybuilding_name(@RequestParam("buildingName")String buildingName);

    @Query("select count(b)>0 from Building b where b.building_name=:buildingName and b.id <> :id ")
    boolean existsByBuilding_nameAndId(@RequestParam("buildingName")String buildingName,@RequestParam("id")Long id);

    @Query("select b from Building b where " +
            "(:buildingName is null or lower(b.building_name) like lower(concat('%',:buildingName,'%') ) ) and" +
            "(:status is null or b.status=:status)")
    List<Building> searchBuilding(@Param("buildingName") String building_name, @Param("status") Integer status);
}
