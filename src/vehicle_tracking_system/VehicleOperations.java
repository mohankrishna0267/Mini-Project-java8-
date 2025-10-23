package vehicle_tracking_system;
import java.util.List;
import java.util.Map;
import java.util.Optional;


public interface VehicleOperations {
    List<Vehicle> listActiveVehicles();
    List<Vehicle> getVehiclesByType(String type);
    List<Vehicle> getInactiveVehicles();
    List<Vehicle> sortByMileageDescending();
    List<Vehicle> sortByModelAlphabetical();
    long countVehiclesByType(String type);
    double averageMileage();
    double totalDistance();
    Map<String, List<Vehicle>> groupVehiclesByStatus();
    List<String> listDistinctVehicleModels();
    List<Vehicle> getTopVehiclesByMileage(int topN);
    boolean areAllVehiclesActive();
    Optional<Vehicle> findFirstVehicleByMileage(double mileage);
    List<Vehicle> listVehiclesAboveAverageMileage();
    List<Vehicle> mergeVehicleListsDeduplicated(List<Vehicle> list1, List<Vehicle> list2);
}
