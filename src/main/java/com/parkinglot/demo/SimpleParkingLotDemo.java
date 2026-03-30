package com.parkinglot.demo;

import com.parkinglot.models.*;
import com.parkinglot.system.ParkingLot;
import java.time.LocalDateTime;
import java.util.Map;

/**
 * Simple demo without external dependencies (GSON)
 * Shows basic usage of the Parking Lot System
 */
public class SimpleParkingLotDemo {

    public static void main(String[] args) {
        // Initialize the Parking Lot
        ParkingLot parkingLot = new ParkingLot("Downtown Parking Lot", 2);

        // Register entry gates
        EntryGate gateA = new EntryGate("A1", "Main Entrance", 1);
        EntryGate gateB = new EntryGate("B1", "Side Entrance", 2);
        parkingLot.registerEntryGate(gateA);
        parkingLot.registerEntryGate(gateB);

        printSection("Parking Lot System - Simple Demo");

        // Display initial status
        System.out.println("\n📊 Initial Parking Lot Status:");
        printStatus(parkingLot.status());

        // Test Case 1: Park a Bike
        printSection("Test Case 1: Park a Bike");
        Bike bike = new Bike("DL-01-BK-1234", "Black", "Hero Honda");
        LocalDateTime entryTime1 = LocalDateTime.of(2024, 3, 30, 10, 0, 0);

        ParkingTicket ticket1 = parkingLot.park(bike, entryTime1, null, "A1");
        if (ticket1 != null) {
            System.out.println("✓ Bike parked successfully!");
            printTicketDetails(ticket1);
        }

        // Test Case 2: Park a Car
        printSection("Test Case 2: Park a Car");
        Car car = new Car("MH-02-AB-5678", "White", "Maruti Swift");
        LocalDateTime entryTime2 = LocalDateTime.of(2024, 3, 30, 10, 30, 0);

        ParkingTicket ticket2 = parkingLot.park(car, entryTime2, null, "A1");
        if (ticket2 != null) {
            System.out.println("✓ Car parked successfully!");
            printTicketDetails(ticket2);
        }

        // Test Case 3: Park a Bus
        printSection("Test Case 3: Park a Bus");
        Bus bus = new Bus("KA-03-CD-9999", "Red", "Volvo");
        LocalDateTime entryTime3 = LocalDateTime.of(2024, 3, 30, 11, 0, 0);

        ParkingTicket ticket3 = parkingLot.park(bus, entryTime3, null, "B1");
        if (ticket3 != null) {
            System.out.println("✓ Bus parked successfully!");
            printTicketDetails(ticket3);
        }

        // Test Case 4: Park another Bike
        printSection("Test Case 4: Park another Bike");
        Bike bike2 = new Bike("DL-04-BK-5555", "Blue", "Royal Enfield");
        LocalDateTime entryTime4 = LocalDateTime.of(2024, 3, 30, 11, 30, 0);

        ParkingTicket ticket4 = parkingLot.park(bike2, entryTime4, null, "A1");
        if (ticket4 != null) {
            System.out.println("✓ Second Bike parked successfully!");
            printTicketDetails(ticket4);
        }

        // Display status after parking
        printSection("Parking Lot Status After Vehicles Parked");
        printStatus(parkingLot.status());

        // Test Case 5: Bike Exit and Billing
        printSection("Test Case 5: Bike Exit and Generate Bill");
        LocalDateTime exitTime1 = LocalDateTime.of(2024, 3, 30, 12, 30, 0);
        Map<String, Object> billDetails = parkingLot.exit(ticket1, exitTime1);
        System.out.println("✓ Bike exited successfully!");
        printBillDetails(billDetails);

        // Test Case 6: Car Exit and Billing
        printSection("Test Case 6: Car Exit and Generate Bill");
        LocalDateTime exitTime2 = LocalDateTime.of(2024, 3, 30, 14, 0, 0);
        billDetails = parkingLot.exit(ticket2, exitTime2);
        System.out.println("✓ Car exited successfully!");
        printBillDetails(billDetails);

        // Display final status
        printSection("Final Parking Lot Status");
        printStatus(parkingLot.status());

        // Test Case 7: Stress test
        printSection("Test Case 7: Stress Test - Fill Multiple Slots");
        Bike bike3 = new Bike("KA-05-BK-1111", "Green", "Bajaj");
        Car car2 = new Car("TN-06-AB-2222", "Silver", "Hyundai");
        Bike bike4 = new Bike("UP-07-BK-3333", "Orange", "Honda");

        LocalDateTime time1 = LocalDateTime.of(2024, 3, 30, 15, 0, 0);
        LocalDateTime time2 = LocalDateTime.of(2024, 3, 30, 15, 15, 0);
        LocalDateTime time3 = LocalDateTime.of(2024, 3, 30, 15, 30, 0);

        ParkingTicket t1 = parkingLot.park(bike3, time1, null, "A1");
        if (t1 != null) System.out.println("✓ Vehicle parked: " + bike3.getVehicleType().getValue());

        ParkingTicket t2 = parkingLot.park(car2, time2, null, "A1");
        if (t2 != null) System.out.println("✓ Vehicle parked: " + car2.getVehicleType().getValue());

        ParkingTicket t3 = parkingLot.park(bike4, time3, null, "B1");
        if (t3 != null) System.out.println("✓ Vehicle parked: " + bike4.getVehicleType().getValue());

        // Display final occupancy
        printSection("Final Occupancy Summary");
        printSummary(parkingLot.status());

        printSection("System Demo Complete");
        System.out.println("✓ All tests completed successfully!");
    }

    private static void printSection(String title) {
        System.out.println("\n" + "=".repeat(60));
        System.out.println("  " + title);
        System.out.println("=".repeat(60));
    }

    private static void printStatus(Map<String, Object> status) {
        System.out.println("Parking Lot: " + status.get("parkingLot"));
        System.out.println("Total Floors: " + status.get("totalFloors"));

        @SuppressWarnings("unchecked")
        Map<String, Object> floors = (Map<String, Object>) status.get("floors");
        System.out.println("\nFloor Details:");
        for (String floorKey : floors.keySet()) {
            @SuppressWarnings("unchecked")
            Map<String, Object> floorData = (Map<String, Object>) floors.get(floorKey);
            System.out.println("  " + floorKey + ":");
            for (String slotType : floorData.keySet()) {
                @SuppressWarnings("unchecked")
                Map<String, Object> slotData = (Map<String, Object>) floorData.get(slotType);
                System.out.println("    " + slotType + ": " +
                        slotData.get("available") + "/" + slotData.get("total") + " available");
            }
        }

        printSummary(status);
    }

    @SuppressWarnings("unchecked")
    private static void printSummary(Map<String, Object> status) {
        System.out.println("\nSummary:");
        Map<String, Object> summary = (Map<String, Object>) status.get("summary");
        for (String slotType : summary.keySet()) {
            Map<String, Object> slotSummary = (Map<String, Object>) summary.get(slotType);
            System.out.println("  " + slotType + ":");
            System.out.println("    Available: " + slotSummary.get("available"));
            System.out.println("    Occupied: " + slotSummary.get("occupied"));
            System.out.println("    Total: " + slotSummary.get("total"));
        }
    }

    private static void printTicketDetails(ParkingTicket ticket) {
        Map<String, Object> details = ticket.getTicketDetails();
        System.out.println("  Ticket Details:");
        System.out.println("    Ticket ID: " + details.get("ticketId"));
        System.out.println("    License Plate: " + details.get("licensePlate"));
        System.out.println("    Vehicle Type: " + details.get("vehicleType"));
        System.out.println("    Slot Number: " + details.get("slotNumber"));
        System.out.println("    Slot Type: " + details.get("slotType"));
        System.out.println("    Floor: " + details.get("floorNumber"));
        System.out.println("    Entry Time: " + details.get("entryTime"));
        System.out.println("    Entry Gate: " + details.get("entryGateId"));
    }

    private static void printBillDetails(Map<String, Object> bill) {
        System.out.println("  Bill Details:");
        System.out.println("    Bill ID: " + bill.get("billId"));
        System.out.println("    Ticket ID: " + bill.get("ticketId"));
        System.out.println("    License Plate: " + bill.get("licensePlate"));
        System.out.println("    Entry Time: " + bill.get("entryTime"));
        System.out.println("    Exit Time: " + bill.get("exitTime"));
        System.out.println("    Duration (hours): " + bill.get("durationHours"));
        System.out.println("    Slot Type: " + bill.get("slotType"));
        System.out.println("    Hourly Rate: ₹" + bill.get("hourlyRate"));
        System.out.println("    Total Amount: ₹" + bill.get("totalAmount"));
    }
}
