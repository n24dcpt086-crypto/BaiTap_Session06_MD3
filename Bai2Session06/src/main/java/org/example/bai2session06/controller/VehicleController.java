package org.example.bai2session06.controller;

import org.example.bai2session06.dto.ApiResponse;
import org.example.bai2session06.dto.PageResponse;
import org.example.bai2session06.dto.VehicleCreateRequest;
import org.example.bai2session06.dto.VehicleResponse;
import org.example.bai2session06.service.VehicleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/vehicles")
public class VehicleController {
    @Autowired
    private VehicleService vehicleService;

    @PostMapping
    public ApiResponse<String> createVehicle(
            @RequestBody VehicleCreateRequest request) {

        vehicleService.createVehicle(request);

        return new ApiResponse<>(
                true,
                "Create vehicle successfully",
                null
        );
    }

    @GetMapping
    public ApiResponse<PageResponse<VehicleResponse>> getVehicles(

            @RequestParam(defaultValue = "0")
            int page,

            @RequestParam(defaultValue = "10")
            int size,

            @RequestParam(required = false)
            String sortBy,

            @RequestParam(required = false)
            String direction,

            @RequestParam(required = false)
            String keyword) {

        return new ApiResponse<>(
                true,
                "Success",
                vehicleService.getPagedVehicles(
                        page,
                        size,
                        sortBy,
                        direction,
                        keyword)
        );
    }
}
