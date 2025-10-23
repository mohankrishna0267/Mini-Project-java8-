package vehicle_tracking_system;
import java.util.List;

public interface FleetOperations {

    void addVehicle(Vehicle vehicle);
    void removeVehicle(int vehicleId);
    void getActiveVehicles();
    void getInactiveVehicles();
    void getVehiclesByType(String type);

    void addDriver(Driver driver);
    void removeDriver(String name);
    void getExperiencedDrivers(int minYears);
    void getDriversOlderThan(int age);

    void addTrip(Trip trip);
    List<Trip> getTripsByDriver(int driverId);
    void getTripsLongerThan(double distance);

    void logFuel(FuelLog fuelLog);
    double getTotalFuelConsumed();

    double getAverageMileage();
    long countVehiclesByType(String type);
}
