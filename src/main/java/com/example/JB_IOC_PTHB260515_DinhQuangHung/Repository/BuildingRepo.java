package com.example.JB_IOC_PTHB260515_DinhQuangHung.Repository;

import com.example.JB_IOC_PTHB260515_DinhQuangHung.Model.Building;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BuildingRepo extends JpaRepository<Building,Long> {
    boolean existsBuildingBybuilding_name(String buildingName);

    @Query("select b from Building b where " +
            "(:building_name is null or lower(b.building_name) like lower(concat('%',:name,'%') ) ) and" +
            "(:status is null or b.status=:status)")
    List<Building> searchBuilding(@Param("building_name") String building_name, @Param("status") Integer status);
}
