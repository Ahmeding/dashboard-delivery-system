package com.hitecart.deliverysystem.dao;

import com.hitecart.deliverysystem.model.Driver;
import com.hitecart.deliverysystem.model.User;
import com.hitecart.deliverysystem.model.enums.DriverExperience;
import jakarta.persistence.LockModeType;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface DriverRepository extends JpaRepository<Driver, Integer> {

    Optional<Driver> findDriverByEmail(String email);

    List<Driver> findAllByEnabled(Boolean isActive);

    /**
     * Retrieves drivers by their operational status.
     *
     * @param operationalActive the required operational status
     * @return the drivers matching the specified status
     */
    List<Driver> findAllByOperationalActive(
            boolean operationalActive
    );

    @Query("""
              SELECT driver
              FROM Driver driver
            """)
    Page<Driver> findAllDrivers(Pageable pageable);

    @Modifying
    @Query("UPDATE Driver d SET d.isAssigned =:isAssigned WHERE d.id IN :ids")
    void bulkUpdateAssignmentStatus(
            @Param("ids") List<Integer> ids,
            @Param("isAssigned") boolean isAssigned);

    /**
     * Finds operational drivers matching the required experience
     * levels without overlapping mission assignments.
     *
     * @param startTime      the requested mission start time
     * @param endTime        the requested mission end time
     * @param requiredLevels the accepted experience levels
     * @return drivers matching the specified criteria
     */
    @Query("""
            SELECT d
            FROM Driver d
            WHERE d.operationalActive = true
            AND d.isAssigned = false
            AND d.experienceLevel IN :requiredLevels
            AND NOT EXISTS (
                SELECT dv
                FROM DriverVehicle dv
                WHERE dv.driver = d
                AND dv.missionVehicle.mission.startDate < :endTime
                AND dv.missionVehicle.mission.endDate > :startTime
            )
            """)
    List<Driver> findAvailableDriversByExperience(
            @Param("startTime") LocalDateTime startTime,
            @Param("endTime") LocalDateTime endTime,
            @Param("requiredLevels") List<DriverExperience> requiredLevels
    );

    // ChauffeurRepository.java
    @EntityGraph(attributePaths = {"stats", "assignments.missionVehicle.mission"})
    List<Driver> findAll();

    Boolean existsByEmailIgnoreCase(String email);

    Boolean existsBySecuNbr(String secuNbr);

    Boolean existsByRib(String rib);

    Boolean existsByDrivingLicenseNbr(String drivingLicenseNbr);

    Boolean existsByPhoneNbr(String phoneNbr);


}
