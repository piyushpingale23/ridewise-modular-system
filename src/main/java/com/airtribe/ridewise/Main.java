package com.airtribe.ridewise;

import com.airtribe.ridewise.model.Driver;
import com.airtribe.ridewise.model.Ride;
import com.airtribe.ridewise.model.Rider;
import com.airtribe.ridewise.repository.DriverRepository;
import com.airtribe.ridewise.repository.RideRepository;
import com.airtribe.ridewise.repository.RiderRepository;
import com.airtribe.ridewise.service.DriverService;
import com.airtribe.ridewise.service.RideService;
import com.airtribe.ridewise.service.RiderService;
import com.airtribe.ridewise.strategy.fare.DefaultFareStrategy;
import com.airtribe.ridewise.strategy.fare.FareStrategy;
import com.airtribe.ridewise.strategy.matching.NearestDriverStrategy;
import com.airtribe.ridewise.strategy.matching.RideMatchingStrategy;
import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        RiderRepository riderRepository = new RiderRepository();
        DriverRepository driverRepository = new DriverRepository();
        RideRepository rideRepository = new RideRepository();

        RiderService riderService = new RiderService(riderRepository);
        DriverService driverService = new DriverService(driverRepository);
        RideMatchingStrategy matchingStrategy = new NearestDriverStrategy();
        FareStrategy fareStrategy = new DefaultFareStrategy();
        RideService rideService = new RideService(rideRepository, riderRepository, driverRepository, matchingStrategy, fareStrategy);

        Scanner scanner = new Scanner(System.in);

        while (true) {

            System.out.println();
            System.out.println("==================================================");
            System.out.println("                 RIDEWISE SYSTEM");
            System.out.println("==================================================");
            System.out.printf("| %-3s | %-35s |%n", "No", "Operation");
            System.out.println("--------------------------------------------------");
            System.out.printf("| %-3s | %-35s |%n", "1", "Add Rider");
            System.out.printf("| %-3s | %-35s |%n", "2", "Add Driver");
            System.out.printf("| %-3s | %-35s |%n", "3", "View Available Drivers");
            System.out.printf("| %-3s | %-35s |%n", "4", "Request Ride");
            System.out.printf("| %-3s | %-35s |%n", "5", "Complete Ride");
            System.out.printf("| %-3s | %-35s |%n", "6", "Cancel Ride");
            System.out.printf("| %-3s | %-35s |%n", "7", "View Rides");
            System.out.printf("| %-3s | %-35s |%n", "8", "Exit");
            System.out.println("==================================================");

            System.out.print("Enter choice: ");
            int choice = scanner.nextInt();
            scanner.nextLine();

            try {

                switch (choice) {

                    case 1 -> {

                        System.out.print("Enter Rider Name     : ");
                        String name = scanner.nextLine();

                        System.out.print("Enter Rider Location : ");
                        String location = scanner.nextLine();

                        Rider rider = riderService.registerRider(name, location);

                        System.out.println("\n========================================");
                        System.out.println("     RIDER REGISTERED SUCCESSFULLY");
                        System.out.println("========================================");
                        System.out.println("Rider ID       : " + rider.getId());
                        System.out.println("Name           : " + rider.getName());
                        System.out.println("Location       : " + rider.getLocation());
                        System.out.println("========================================");
                    }

                    case 2 -> {

                        System.out.print("Enter Driver Name     : ");
                        String name = scanner.nextLine();

                        System.out.print("Enter Driver Location : ");
                        String location = scanner.nextLine();

                        Driver driver = driverService.registerDriver(name, location);

                        System.out.println("\n========================================");
                        System.out.println("     DRIVER REGISTERED SUCCESSFULLY");
                        System.out.println("========================================");
                        System.out.println("Driver ID       : " + driver.getId());
                        System.out.println("Name            : " + driver.getName());
                        System.out.println("Location        : " + driver.getCurrentLocation());
                        System.out.println("Available       : " + driver.isAvailable());
                        System.out.println("Completed Rides : " + driver.getCompletedRides());
                        System.out.println("========================================");
                    }

                    case 3 -> {

                        List<Driver> drivers = driverService.getAvailableDrivers();

                        if (drivers.isEmpty()) {
                            System.out.println("No drivers available.");
                            break;
                        }

                        System.out.println("\n+----+----------------------+----------------------+------------+");
                        System.out.println("| ID | Name                 | Location             | Available  |");
                        System.out.println("+----+----------------------+----------------------+------------+");
                        for (Driver driver : drivers) {
                            System.out.printf("| %-2d | %-20s | %-20s | %-10s |%n",
                                    driver.getId(), driver.getName(), driver.getCurrentLocation(), driver.isAvailable());
                        }
                        System.out.println("+----+----------------------+----------------------+------------+");
                    }

                    case 4 -> {

                        System.out.print("Enter Rider ID : ");
                        Long riderId = scanner.nextLong();

                        System.out.print("Enter Distance (KM) : ");
                        double distance = scanner.nextDouble();

                        Ride ride = rideService.requestRide(riderId, distance);

                        System.out.println("\n========================================");
                        System.out.println("        RIDE ASSIGNED SUCCESSFULLY");
                        System.out.println("========================================");
                        System.out.println("Ride ID        : " + ride.getId());
                        System.out.println("Rider          : " + ride.getRider().getName());
                        System.out.println("Driver         : " + ride.getDriver().getName());
                        System.out.println("Distance (KM)  : " + ride.getDistance());
                        System.out.println("Status         : " + ride.getStatus());
                        System.out.println("========================================");
                    }

                    case 5 -> {

                        System.out.print("Enter Ride ID : ");
                        Long rideId = scanner.nextLong();

                        rideService.completeRide(rideId);

                        System.out.println("\n========================================");
                        System.out.println("       RIDE COMPLETED SUCCESSFULLY");
                        System.out.println("========================================");
                    }

                    case 6 -> {

                        System.out.print("Enter Ride ID : ");
                        Long rideId = scanner.nextLong();

                        rideService.cancelRideByRider(rideId);

                        System.out.println("\nRide cancelled successfully.");

                    }

                    case 7 -> {

                        List<Ride> rides = rideService.getAllRides();

                        if (rides.isEmpty()) {
                            System.out.println("No rides found.");
                            break;
                        }

                        System.out.println("\n+----+------------+------------+----------+-------------+");
                        System.out.println("| ID | Rider      | Driver     | Distance | Status      |");
                        System.out.println("+----+------------+------------+----------+-------------+");

                        for (Ride ride : rides) {
                            System.out.printf(
                                    "| %-2d | %-10s | %-10s | %-8.2f | %-11s |%n",
                                    ride.getId(), ride.getRider().getName(), ride.getDriver().getName(), ride.getDistance(), ride.getStatus()
                            );
                        }

                        System.out.println("+----+------------+------------+----------+-------------+");
                    }

                    case 8 -> {
                        System.out.println("\n========================================");
                        System.out.println("     THANK YOU FOR USING RIDEWISE");
                        System.out.println("========================================");
                        System.exit(0);
                    }

                    default -> System.out.println("Invalid choice");
                }

            } catch (Exception ex) {
                System.out.println(ex.getMessage());
            }
        }
    }
}