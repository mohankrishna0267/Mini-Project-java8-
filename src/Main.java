import vehicle_tracking_system.Driver;
import vehicle_tracking_system.FleetImpl;
import vehicle_tracking_system.Trip;
import vehicle_tracking_system.Vehicle;

import java.time.LocalDate;

import static vehicle_tracking_system.DataStoring.lv;
import static vehicle_tracking_system.DataStoring.ld;
import static vehicle_tracking_system.DataStoring.lt;
import static vehicle_tracking_system.DataStoring.lf;


public class Main {
    public static void main(String[] args) {
         FleetImpl fi = new FleetImpl(lv,ld,lt,lf);

         fi.getActiveVehicles();
         System.out.println();

         fi.getVehiclesAbovexMilage(15);
         System.out.println();

        fi.getExperiencedDrivers(5);
        System.out.println();

        fi.getTripsLongerThan(100);
        System.out.println();

        fi.getVehiclesByType("Truck");
        System.out.println();

        System.out.println(fi.getTripsByDriver(3));
        System.out.println();

        fi.getInactiveVehicles();
        System.out.println();

        fi.getDriversOlderThan(50);
        System.out.println();


        fi.sortVehiclesByMileageDesc();
        System.out.println();

        System.out.println(fi.sortDriversByExperience());
        System.out.println();

        fi.sortTripsByDistance();
        System.out.println();

        fi.sortVehiclesByModel();
        System.out.println();

        fi.sortTripsByDate();
        System.out.println();

        System.out.println(fi.countVehiclesByType("Truck"));
        System.out.println();

        System.out.println(fi.getAverageMileage());
        System.out.println();

        System.out.println(fi.getTotalFuelConsumed());
        System.out.println();

        System.out.println(fi.getTotalDistanceCovered());
        System.out.println();

        System.out.println(fi.getMaxTripDistance());
        System.out.println();

        System.out.println(fi.getMinFuelConsumed());
        System.out.println();

        System.out.println(fi.tripCountPerDriver());
        System.out.println();

        System.out.println(fi.groupTripsByVehicleType());

        System.out.println(fi.getDistinctVehicleModels());
        System.out.println();

        fi.getTop5VehiclesByHighMileage();
        System.out.println();

        fi.getFirst3TripsOfDriver(2);
        System.out.println();

        System.out.println(fi.allVehiclesActive());
        System.out.println();

        System.out.println(fi.anyTripAbovexKm(500));
        System.out.println();

        System.out.println(fi.firstVehicleWithMilagex(9));
        System.out.println();

        System.out.println(fi.findAnyDriverx(30));
        System.out.println();

        System.out.println(fi.getTotalFuelCost());
        System.out.println();

        System.out.println(fi.getSumOfDriversExperience());
        System.out.println();

        System.out.println(fi.getVehiclesAboveAverage());
        System.out.println();

        System.out.println(fi.getDriversWithMoreThan3Trips());
        System.out.println();

        fi.getTripsWithEfficiency(10);
        System.out.println();

        fi.sortTripsByFuelEfficiency();
        System.out.println();

        System.out.println(fi.groupTripsByVehicleType());
        System.out.println();

        System.out.println(fi.groupTripsByDriver());
        System.out.println();

        System.out.println(fi.groupVehiclesByStatus());
        System.out.println();

        System.out.println(fi.groupTripsByMonth());
        System.out.println();

        System.out.println(fi.groupDriversBYLicenseType());
        System.out.println();

        Vehicle v = new Vehicle("Bus","Tata",65,"Active",11.1);

        fi.addVehicle(v);
        for(int i=0;i<lv.size();i++)
            System.out.println(lv.get(i));
        System.out.println();

        fi.removeVehicle(6);
        for(int i=0;i<lv.size();i++)
            System.out.println(lv.get(i));
        System.out.println();

        Driver d = new Driver("mohan",23,12,"Heavy");

        fi.addDriver(d);
        for(int i=0;i<ld.size();i++)
            System.out.println(ld.get(i));
        System.out.println();

        fi.removeDriver("mohan");
        for(int i=0;i<ld.size();i++)
            System.out.println(ld.get(i));
        System.out.println();

        for(int i=0;i<lt.size();i++)
            System.out.println(lt.get(i));
        System.out.println();

        Trip t = new Trip(1,1,155, LocalDate.of(2025,9,3),43);

        fi.addTrip(t);
        for(int i=0;i<lt.size();i++)
            System.out.println(lt.get(i));
        System.out.println();


    }
}