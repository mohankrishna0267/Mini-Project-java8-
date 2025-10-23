package vehicle_tracking_system;
import java.util.List;
import java.util.Map;
import java.util.Optional;


public interface DriverOperations {
    List<Driver> listExperiencedDrivers(int minYears);
    List<Driver> listDriversOlderThan(int age);
    List<Driver> sortDriversByExperience();
    Map<String, List<Driver>> groupDriversByLicenseType();
    Optional<Driver> findDriverByAge(int age);
    int totalExperienceYears();
    List<Driver> findDriversWithTripsMoreThan(int tripCount);
    Map<Integer, Long> countTripsPerDriver();
}