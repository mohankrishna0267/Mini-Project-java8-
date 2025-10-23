package vehicle_tracking_system;

import java.time.LocalDate;

public class FuelLog {
    int vehicleId;
    LocalDate date;
    double liters;
    double cost;

    public FuelLog(int vehicleId, LocalDate date, double liters, double cost) {
        this.vehicleId = vehicleId;
        this.date = date;
        this.liters = liters;
        this.cost = cost;
    }

    public int getVehicleId() {return vehicleId;}
    public void setVehicleId(int vehicleId) {this.vehicleId = vehicleId;}

    public LocalDate getDate() {return date;}
    public void setDate(LocalDate date) {this.date = date;}

    public double getLiters() {return liters;}
    public void setLiters(double liters) {this.liters = liters;}

    public double getCost() {return cost;}
    public void setCost(double cost) {this.cost = cost;}

    @Override
    public String toString() {
        return "FuelLog{" +
                " vehicleId : " + vehicleId +
                ", date : " + date +
                ", liters : " + liters +
                ", cost : " + cost +
                '}';
    }
}
