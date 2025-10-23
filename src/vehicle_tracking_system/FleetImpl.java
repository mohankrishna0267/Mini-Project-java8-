package vehicle_tracking_system;

import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class FleetImpl implements FleetOperations {
    private List<Vehicle> vehicles;
    private List<Driver> drivers;
    private List<Trip> trips;
    private List<FuelLog> fuelLogs;

    public FleetImpl(List vehicles, List drivers, List trips, List fuelLogs) {
        this.vehicles = vehicles;
        this.drivers = drivers;
        this.trips  = trips;
        this.fuelLogs = fuelLogs;
    }

    @Override
    public void addVehicle(Vehicle vehicle) {
        vehicles.add(vehicle);
    }

    @Override
    public void removeVehicle(int vehicleId) {
        vehicles.removeIf(v -> v.getId() == vehicleId);
    }

    @Override
    public void addDriver(Driver driver) {
        drivers.add(driver);
    }

    @Override
    public void removeDriver(String name){
         drivers.removeIf((d)-> d.getName().equalsIgnoreCase(name));
    }

    @Override
    public void addTrip(Trip trip) {
        trips.add(trip);
    }

    @Override
    public void logFuel(FuelLog fuelLog) {
        fuelLogs.add(fuelLog);
    }

    @Override
    public void getActiveVehicles() {
        vehicles.stream().filter((v) -> v.getStatus().equalsIgnoreCase("ACTIVE")).forEach((v) -> {System.out.println(v);});
    }

    public void getVehiclesAbovexMilage(int x) {
        vehicles.stream().filter((v) -> v.getMilage() > x).forEach((v) -> System.out.println(v));
    }

    @Override
    public void getExperiencedDrivers(int x) {
        drivers.stream().filter((d) -> d.getExp() > x).forEach((d) -> System.out.println(d));
    }

    @Override
    public void getTripsLongerThan(double d) {
        trips.stream().filter((t) -> t.getDistance() > d).forEach((t) -> System.out.println(t));
    }

    @Override
    public void getVehiclesByType(String type) {
        vehicles.stream().filter((v) -> v.getType().equalsIgnoreCase(type)).forEach(System.out::println);
    }

    @Override
    public List<Trip> getTripsByDriver(int driverId) {
        return trips.stream().filter(t -> t.getDriverId() == driverId).collect(Collectors.toList());
    }

    @Override
    public void getInactiveVehicles() {
        vehicles.stream().filter(v -> v.getStatus().equalsIgnoreCase("Inactive")).forEach(System.out::println);
    }

    @Override
    public void getDriversOlderThan(int age) {
        drivers.stream().filter(d -> d.getAge() > age).forEach(System.out::println);
    }

    //sorting------------------------------------------------------------------------------------------
    public void sortVehiclesByMileageDesc() {
        vehicles.stream().sorted(Comparator.comparingDouble(Vehicle::getMilage).reversed()).forEach(System.out::println);
    }

    public List<Driver> sortDriversByExperience() {
        return drivers.stream().sorted(Comparator.comparingInt(Driver::getExp)).toList();
    }

    public void sortTripsByDistance() {
        trips.stream().sorted(Comparator.comparingDouble(Trip::getDistance)).forEach(System.out::println);
    }

    public void sortVehiclesByModel() {
        vehicles.stream().sorted(Comparator.comparing(Vehicle::getModel)).forEach(System.out::println);
    }

    public void sortTripsByDate() {
        trips.stream().sorted(Comparator.comparing(Trip::getTripDate)).forEach(System.out::println);
    }

    //aggregation---------------------------------------------------------------------------------
    @Override
    public long countVehiclesByType(String type) {
        return vehicles.stream().filter((v) -> v.getType().equalsIgnoreCase(type)).count();
    }

    @Override
    public double getAverageMileage() {
        return vehicles.stream().mapToDouble(Vehicle::getMilage).average().orElse(0);
    }

    @Override
    public double getTotalFuelConsumed() {
        return trips.stream().mapToDouble(Trip::getFuelConsumed).sum();
    }

    public double getMaxTripDistance() {
        return trips.stream().mapToDouble(Trip::getDistance).max().orElse(0.0);
    }

    public double getMinFuelConsumed() {
        return trips.stream().mapToDouble(Trip::getFuelConsumed).min().orElse(0.0);
    }

    public Map<Integer, Long> tripCountPerDriver() {
        return trips.stream().collect(Collectors.groupingBy(Trip::getDriverId, Collectors.counting()));
    }

    //grouping-----------------------------------------------------------------------------------
    public Map<String, List<Trip>> groupTripsByVehicleType() {
        Map<Integer, Vehicle> vm = vehicles.stream().collect(Collectors.toMap(Vehicle::getId, v -> v));

        return trips.stream().collect(Collectors.groupingBy(trip -> {
            Vehicle v = vm.get(trip.vehicleId);
            return (v != null) ? v.getType() : "Unknown";
        }));
    }

    public Map<String, List<Trip>> groupTripsByDriver() {
        Map<Integer, Driver> dm = drivers.stream().collect(Collectors.toMap(Driver::getId, d -> d));

        return trips.stream().collect(Collectors.groupingBy(trip -> {
            Driver d = dm.get(trip.driverId);
            return (d != null) ? d.getName() : "Unknown";
        }));
    }

    public Map<String, List<Vehicle>> groupVehiclesByStatus() {
        return vehicles.stream().collect(Collectors.groupingBy(Vehicle::getStatus));
    }

    public Map<Integer, List<Trip>> groupTripsByMonth() {
        return trips.stream().collect(Collectors.groupingBy(t -> t.getTripDate().getMonthValue()));
    }

    public Map<String, List<Driver>> groupDriversBYLicenseType() {
        return drivers.stream().collect(Collectors.groupingBy(Driver::getLicenseType));
    }

    //distinct and limit----------------------------------------------------------------------
    public List<String> getDistinctVehicleModels() {
        return vehicles.stream().map(Vehicle::getModel).distinct().toList();
    }

    public void getTop5VehiclesByHighMileage() {
        vehicles.stream().sorted(Comparator.comparingDouble(Vehicle::getMilage).reversed()).limit(5).forEach(System.out::println);
    }

    public void getFirst3TripsOfDriver(int id) {
        trips.stream().filter(t -> t.getDriverId() == id).limit(3).forEach(System.out::println);
    }

    //finding and matching--------------------------------------------------------------------------
    public boolean allVehiclesActive() {
        return vehicles.stream().allMatch((v) -> v.getStatus().equalsIgnoreCase("Active"));
    }

    public boolean anyTripAbovexKm(int x) {
        return trips.stream().anyMatch((d) -> d.getDistance() > x);
    }

    public Optional<Vehicle> firstVehicleWithMilagex(double mileage) {
        return vehicles.stream().filter(v -> v.getMilage() > mileage).findFirst();
    }

    public Optional<Driver> findAnyDriverx(int age) {
        return drivers.stream().filter((d) -> d.getAge() < age).findAny();
    }

    // reduction----------------------------------------------------------------------------------
    public double getTotalFuelCost() {
        return fuelLogs.stream().mapToDouble(FuelLog::getCost).reduce(0.0, Double::sum);
    }

    public double getTotalDistanceCovered() {
        return trips.stream().mapToDouble(Trip::getDistance).reduce(0.0, Double::sum);
    }

    public int getSumOfDriversExperience() {
        return drivers.stream().mapToInt(Driver::getExp).reduce(0, Integer::sum);
    }

    // advance / custom---------------------------------------------------------------------------
    public List<Vehicle> getVehiclesAboveAverage() {
        double avgMilage = getAverageMileage();
        return vehicles.stream().filter(v -> v.getMilage() > avgMilage).toList();
    }

    public List<Driver> getDriversWithMoreThan3Trips() {
        Map<Integer, Long> tripsPerDriver = tripCountPerDriver();
        return drivers.stream().filter(d -> tripsPerDriver.getOrDefault(d.getId(), 0L) > 2)
                .collect(Collectors.toList());
    }

    public void getTripsWithEfficiency(int x) {
        trips.stream().filter(t -> (t.getDistance() / t.getFuelConsumed()) < x).forEach(System.out::println);
    }

    public List<Vehicle> mergeVehicleLists(List<Vehicle> list1, List<Vehicle> list2) {
        return Stream.concat(list1.stream(), list2.stream()).distinct().toList();
    }

    public void sortTripsByFuelEfficiency() {
        trips.stream().sorted(Comparator.comparingDouble(t -> t.getDistance() / t.getFuelConsumed())).forEach(System.out::println);
    }
}