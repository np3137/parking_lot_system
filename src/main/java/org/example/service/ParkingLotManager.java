package org.example.service;

import org.example.common.SpotType;
import org.example.domain.parkingFloor.Floor;
import org.example.domain.parkingLot.ParkingLot;
import org.example.domain.parkingSpot.ParkingSpot;
import org.example.domain.ticket.Ticket;
import org.example.domain.vehicle.Vehicle;
import org.example.strategy.SpotAllocationStrategy;
import org.example.strategy.payment.PaymentStrategy;
import org.example.strategy.pricing.PricingStrategy;

public class ParkingLotManager {
    private final PricingStrategy pricingStrategy;
    private final SpotAllocationStrategy spotAllocationStrategy;
    private final PaymentStrategy paymentStrategy;

    public ParkingLotManager(PricingStrategy pricingStrategy,
                             SpotAllocationStrategy spotAllocationStrategy,
                             PaymentStrategy paymentStrategy) {
        this.pricingStrategy = pricingStrategy;
        this.spotAllocationStrategy = spotAllocationStrategy;
        this.paymentStrategy = paymentStrategy;
    }

    public Ticket park(ParkingLot parkingLot, Vehicle vehicle) throws Exception {
        ParkingSpot spot = findSpot(parkingLot, vehicle);
        if (spot == null) {
            throw new Exception("No spot available for " + vehicle.getVehicleType());
        }

        Ticket ticket = new Ticket(vehicle, spot);
        if (!spot.assign(vehicle, ticket.getTicketId())) {
            throw new Exception("Could not assign spot");
        }

        parkingLot.addTicket(ticket);
        return ticket;
    }

    public boolean unpark(ParkingLot parkingLot, String ticketId) {
        Ticket ticket = parkingLot.getTicket(ticketId);
        if (ticket == null) return false;

        long hours = ticket.getHours();
        double fee = pricingStrategy.calculate(hours, ticket.getVehicle().getVehicleType());
        ticket.exit(fee);

        boolean paid = paymentStrategy.pay(fee);
        if (!paid) return false;

        ticket.pay();
        ParkingSpot spot = ticket.getSpot();
        spot.free();
        parkingLot.removeTicket(ticketId);
        return true;
    }

    public int getAvailability(ParkingLot parkingLot, SpotType type) {
        int count = 0;
        for (Floor floor : parkingLot.getFloors()) {
            for (ParkingSpot spot : floor.getSpots().values()) {
                if (spot.getType() == type && spot.isAvailable()) {
                    count++;
                }
            }
        }
        return count;
    }

    private ParkingSpot findSpot(ParkingLot parkingLot, Vehicle vehicle) {
        return spotAllocationStrategy.findSpot(vehicle, parkingLot.getFloors());
    }
}