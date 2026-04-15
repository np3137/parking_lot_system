package org.example.domain.ticket;

import org.example.common.PaymentStatus;
import org.example.domain.parkingSpot.ParkingSpot;
import org.example.domain.vehicle.Vehicle;

import java.util.Date;
import java.util.UUID;

public class Ticket {
    private String ticketId;
    private Date entryTime;
    private Date exitTime;
    private Vehicle vehicle;
    private ParkingSpot spot;
    private double fee;
    private PaymentStatus status;

    public Ticket(Vehicle vehicle, ParkingSpot spot) {
        this.ticketId = "TKT-" + UUID.randomUUID().toString().substring(0, 8);
        this.entryTime = new Date();
        this.vehicle = vehicle;
        this.spot = spot;
        this.status = PaymentStatus.PENDING;
    }

    public void exit(double calculatedFee) {
        this.exitTime = new Date();
        this.fee = calculatedFee;
    }

    public void pay() {
        this.status = PaymentStatus.COMPLETED;
    }

    public long getHours() {
        Date end = exitTime != null ? exitTime : new Date();
        long diff = end.getTime() - entryTime.getTime();
        return Math.max(1, (diff + 3599999) / 3600000);
    }

    public String getTicketId() {
        return ticketId;
    }

    public Vehicle getVehicle() {
        return vehicle;
    }

    public ParkingSpot getSpot() {
        return spot;
    }

    public double getFee() {
        return fee;
    }

    public boolean isPaid() {
        return status == PaymentStatus.COMPLETED;
    }
}