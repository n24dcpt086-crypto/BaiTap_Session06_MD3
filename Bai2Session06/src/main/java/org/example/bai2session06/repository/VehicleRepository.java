package org.example.bai2session06.repository;

import org.example.bai2session06.dto.VehicleResponse;
import org.example.bai2session06.entity.Vehicle;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface VehicleRepository extends JpaRepository<Vehicle, Long> {
    @Query("""
            SELECT new com.example.parking.dto.response.VehicleResponse(
                    v.id,
                    v.licensePlate,
                    v.color,
                    v.type
            )
            FROM Vehicle v
            WHERE (:keyword IS NULL
                    OR LOWER(v.licensePlate) LIKE LOWER(CONCAT('%', :keyword, '%'))
                    OR LOWER(v.color) LIKE LOWER(CONCAT('%', :keyword, '%')))
            """)
    Page<VehicleResponse> findAllByKeyword(@Param("keyword") String keyword,
                                           Pageable pageable);
}
