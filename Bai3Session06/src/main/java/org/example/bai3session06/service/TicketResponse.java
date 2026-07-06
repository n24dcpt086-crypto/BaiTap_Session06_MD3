package org.example.bai3session06.service;

public TicketResponse getTicket(Long ticketId) {
    ParkingTicket ticket = parkingTicketRepository.findById(ticketId)
            .orElseThrow(() -> new RuntimeException("Ticket not found"));

    return new TicketResponse(
            ticket.getId(),
            ticket.getVehicle().getLicensePlate(),
            ticket.getZone().getName(),
            ticket.getCheckInTime(),
            ticket.getCheckOutTime()
    );
}
