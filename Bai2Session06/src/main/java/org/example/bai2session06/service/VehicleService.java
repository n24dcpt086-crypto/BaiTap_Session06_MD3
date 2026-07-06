package org.example.bai2session06.service;
import com.example.parking.dto.request.VehicleCreateRequest;
import com.example.parking.dto.response.PageResponse;
import com.example.parking.dto.response.VehicleResponse;
import com.example.parking.entity.Vehicle;
import com.example.parking.repository.VehicleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;

@Service
public class VehicleService {
    @Autowired
    private VehicleRepository vehicleRepository;

    public void createVehicle(VehicleCreateRequest request) {

        Vehicle vehicle = new Vehicle();

        vehicle.setLicensePlate(request.getLicensePlate());
        vehicle.setColor(request.getColor());
        vehicle.setType(request.getVehicleType());

        vehicleRepository.save(vehicle);
    }

    public PageResponse<VehicleResponse> getPagedVehicles(
            int page,
            int size,
            String sortBy,
            String direction,
            String keyword) {

        if (page < 0) {
            page = 0;
        }

        Sort sort = Sort.unsorted();

        if (sortBy != null && direction != null) {

            if (direction.equalsIgnoreCase("DESC")) {
                sort = Sort.by(sortBy).descending();
            } else {
                sort = Sort.by(sortBy).ascending();
            }

        }

        Pageable pageable = PageRequest.of(page, size, sort);

        Page<VehicleResponse> result =
                vehicleRepository.findAllByKeyword(keyword, pageable);

        return new PageResponse<>(
                result.getContent(),
                result.getNumber(),
                result.getSize(),
                result.getTotalElements(),
                result.getTotalPages(),
                result.isLast()
        );
    }
}
