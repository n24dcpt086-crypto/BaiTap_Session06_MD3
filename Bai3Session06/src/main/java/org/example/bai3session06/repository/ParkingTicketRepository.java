package org.example.bai3session06.repository;

public class ParkingTicketRepository extends JpaRepository<ParkingTicket, Long> {
    Optional<ParkingTicket>
    findFirstByVehicleIdAndCheckOutTimeIsNullOrderByCheckInTimeDesc(Long vehicleId);

}
