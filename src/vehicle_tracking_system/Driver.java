package vehicle_tracking_system;

public class Driver {
    static int id1=1;
    int id;
    String name;
    int age;
    int exp;
    String licenseType;

    public Driver(String name,int age, int exp, String licenseType) {
        this.id=id1++;
        this.name = name;
        this.age = age;
        this.exp = exp;
        this.licenseType = licenseType;
    }

    public int getId() {return id;}
    //public  void setId(int id) {Driver.id = id;}

    public String getName() {return name;}
    public void setName(String name) {this.name = name;}

    public int getAge() {return age;}
    public void setAge(int age) {this.age = age;}

    public int getExp() {return exp;}
    public void setExp(int exp) {this.exp = exp;}

    public String getLicenseType() {return licenseType;}
    public void setLicenseType(String licenseType) {this.licenseType = licenseType;}

    @Override
    public String toString() {
        return "Driver{" +
                " Id : " + id +
                ", Name : " + name +
                ", Age : " + age +
                ", Exp : " + exp +
                ", LicenseType : " + licenseType +
                '}';
    }
}
