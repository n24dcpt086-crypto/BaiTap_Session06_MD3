package org.example.bai3session06.controller;
import com.example.parking.dto.request.TicketRequest;
import com.example.parking.dto.response.ApiResponse;
import com.example.parking.dto.response.TicketResponse;
import com.example.parking.service.ParkingService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/tickets")
public class ParkingController {
    private final ParkingService parkingService;

    public ParkingController(ParkingService parkingService) {
        this.parkingService = parkingService;
    }

    @PostMapping("/check-in")
    public ApiResponse<TicketResponse> checkIn(
            @RequestBody TicketRequest request) {

        return new ApiResponse<>(
                true,
                "Check in successfully",
                parkingService.checkIn(request)
        );
    }

    @PutMapping("/check-out/{vehicleId}")
    public ApiResponse<TicketResponse> checkOut(
            @PathVariable Long vehicleId) {

        return new ApiResponse<>(
                true,
                "Check out successfully",
                parkingService.checkOut(vehicleId)
        );
    }
}
