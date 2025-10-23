package vehicle_tracking_system;

public class Vehicle {
    static int id1=1;
    int id;
    String type;
    String model;
    int capacity;
    String status;
    double milage;

    public Vehicle(String type,String model,int capacity,String status,double milage){
        this.id=id1++;
         this.type=type;
         this.model=model;
         this.capacity=capacity;
         this.status=status;
         this.milage=milage;
    }

    public int getCapacity() {return capacity;}
    public void setCapacity(int capacity) {this.capacity = capacity;}

    public  int getId() {return id;}
    //public  void setId(int id) {Vehicle.id = id;}

    public double getMilage() {return milage;}
    public void setMilage(double milage) {this.milage = milage;}

    public String getModel() {return model;}
    public void setModel(String model) {this.model = model;}

    public String getStatus() {return status;}
    public void setStatus(String status) {this.status = status;}

    public String getType() {return type;}
    public void setType(String type) {this.type = type;}

    @Override
    public String toString() {
        return "Vehicle{" +
                "Id : " + id+
                ", Type : " + type +
                ", Model : " + model +
                ", Capacity : " + capacity +
                ", Status : " + status +
                ", Milage : " + milage +
                '}';
    }
}
