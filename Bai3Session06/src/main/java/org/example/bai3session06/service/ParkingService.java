package org.example.bai3session06.service;

import jakarta.transaction.Transactional;
import org.example.bai3session06.dto.TicketRequest;
import org.example.bai3session06.dto.TicketResponse;
import org.example.bai3session06.repository.ParkingTicketRepository;
import org.example.bai3session06.repository.ZoneRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class ParkingService {
    private final ParkingTicketRepository parkingTicketRepository;
    private final VehicleRepository vehicleRepository;
    private final ZoneRepository zoneRepository;

    public ParkingService(ParkingTicketRepository parkingTicketRepository,
                          VehicleRepository vehicleRepository,
                          ZoneRepository zoneRepository) {
        this.parkingTicketRepository = parkingTicketRepository;
        this.vehicleRepository = vehicleRepository;
        this.zoneRepository = zoneRepository;
    }

    @Transactional
    public TicketResponse checkIn(TicketRequest request) {

        Vehicle vehicle = vehicleRepository.findById(request.getVehicleId())
                .orElseThrow(() -> new RuntimeException("Vehicle not found"));

        Zone zone = zoneRepository.findById(request.getZoneId())
                .orElseThrow(() -> new RuntimeException("Zone not found"));

        if (zone.getOccupiedSpots() >= zone.getCapacity()) {
            throw new RuntimeException("Zone is full");
        }

        ParkingTicket ticket = new ParkingTicket();

        ticket.setVehicle(vehicle);
        ticket.setZone(zone);
        ticket.setCheckInTime(LocalDateTime.now());

        zone.setOccupiedSpots(zone.getOccupiedSpots() + 1);

        parkingTicketRepository.save(ticket);
        zoneRepository.save(zone);

        return new TicketResponse(
                ticket.getId(),
                vehicle.getLicensePlate(),
                zone.getName(),
                ticket.getCheckInTime(),
                ticket.getCheckOutTime()
        );
    }

    @Transactional
    public TicketResponse checkOut(Long vehicleId) {

        ParkingTicket ticket = parkingTicketRepository
                .findFirstByVehicleIdAndCheckOutTimeIsNullOrderByCheckInTimeDesc(vehicleId)
                .orElseThrow(() -> new RuntimeException("Ticket not found"));

        ticket.setCheckOutTime(LocalDateTime.now());

        Zone zone = ticket.getZone();
        zone.setOccupiedSpots(zone.getOccupiedSpots() - 1);

        parkingTicketRepository.save(ticket);
        zoneRepository.save(zone);

        return new TicketResponse(
                ticket.getId(),
                ticket.getVehicle().getLicensePlate(),
                zone.getName(),
                ticket.getCheckInTime(),
                ticket.getCheckOutTime()
        );
    }
}
