package vehicle_tracking_system;

import java.time.LocalDate;

public class Trip {
    static int tripId1=1;
    int tripId;
    int vehicleId;
    int driverId;
    double distance;
    LocalDate tripDate;
    double fuelConsumed;

    public Trip(int vehicleId, int driverId, double distance, LocalDate tripDate, double fuelConsumed){
        this.tripId=tripId1++;
        this.distance = distance;
        this.vehicleId = vehicleId;
        this.tripDate = tripDate;
        this.fuelConsumed = fuelConsumed;
        this.driverId = driverId;
    }

    public double getDistance() {return distance;}
    public void setDistance(double distance) {this.distance = distance;}

    public int getDriverId() {return driverId;}
    public void setDriverId(int driverId) {this.driverId = driverId;}

    public double getFuelConsumed() {return fuelConsumed;}
    public void setFuelConsumed(double fuelConsumed) {this.fuelConsumed = fuelConsumed;}

    public LocalDate getTripDate() {return tripDate;}
    public void setTripDate(LocalDate tripDate) {this.tripDate = tripDate;}

    public int getTripId() {return tripId;}
    public void setTripId(int tripId) {this.tripId = tripId;}

    public int getVehicleId() {return vehicleId;}
    public void setVehicleId(int vehicleId) {this.vehicleId = vehicleId;}

    @Override
    public String toString() {
        return "Trip{" +
                " tripId : " + tripId +
                ", vehicleId : " + vehicleId +
                ", driverId : " + driverId +
                ", distance : " + distance +
                ", tripDate : " + tripDate +
                ", fuelConsumed : " + fuelConsumed +
                '}';
    }
}
