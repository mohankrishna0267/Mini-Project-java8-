package vehicle_tracking_system;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class DataStoring {

     public static List<Vehicle> lv = new ArrayList<>(Arrays.asList(
                new Vehicle("Truck","Volvo FH", 100, "Active",8.5),
                new Vehicle("Car", "Toyota Innova",7 , "Active",16.0),
                new Vehicle("Truck", "Tata Ace",20 , "Inactive",12.0),
                new Vehicle("Car", "Honda City", 5 , "Active", 18.5),
                new Vehicle("Bus", "Mahindra Bus",  75, "Inactive",9.0)
        ));

       public static List<Driver> ld = new ArrayList<>(Arrays.asList(
                new Driver("Alice", 45, 10, "Heavy"),
                new Driver("Bob", 52, 20, "Heavy"),
                new Driver("Charlie", 30, 4, "Light"),
                new Driver("David", 55, 25, "Heavy"),
                new Driver("Eve", 23, 2, "Light")
        ));

       public static List<Trip> lt = new ArrayList<>(Arrays.asList(
                new Trip(1, 1,  500, LocalDate.of(2025, 9, 1), 60),
                new Trip(2, 2,  120, LocalDate.of(2025, 9, 5), 8),
                new Trip(3, 3,  90, LocalDate.of(2025, 9, 10), 10),
                new Trip(4, 4,  50, LocalDate.of(2025, 9, 12), 5),
                new Trip(5, 1,  700, LocalDate.of(2025, 9, 15), 80),
                new Trip(6, 2,  200, LocalDate.of(2025, 9, 20), 15),
                new Trip(7, 5,  400, LocalDate.of(2025, 9, 25), 50),
                new Trip(2, 2,  145, LocalDate.of(2025,9,25),35)
        ));


       public static List<FuelLog> lf = new ArrayList<>(Arrays.asList(
                new FuelLog(1, LocalDate.of(2025,9,11), 1.2,120),
                new FuelLog(2, LocalDate.of(2025,9,13), 1.5,150),
                new FuelLog(3, LocalDate.of(2025,9,15), 0.8,80)
        ));

}


