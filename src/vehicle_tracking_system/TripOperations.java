package vehicle_tracking_system;
import java.util.List;
import java.util.Map;


public interface TripOperations {
    List<Trip> findTripsLongerThan(double distanceKm);
    List<Trip> findTripsByDriver(int driverId);
    List<Trip> sortTripsByDistance();
    List<Trip> sortTripsByDate();
    double totalFuelConsumed();
    double maxSingleTripDistance();
    double minFuelConsumed();
    Map<String, List<Trip>> groupTripsByVehicleType();
    Map<Integer, List<Trip>> groupTripsByDriver();
    Map<String, List<Trip>> groupTripsByMonthYear();
    List<Trip> getFirstNTripsOfDriver(int driverId, int n);
    boolean anyTripWithDistance(double distance);
    double totalKilometersByAllTrips();
    List<Trip> findTripsByFuelEfficiency(double minEfficiency);
    List<Trip> sortTripsByFuelEfficiency();
}