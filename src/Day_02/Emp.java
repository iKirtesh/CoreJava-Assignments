package Day_02;

public class Emp {
    private int id;
    private String name;
    private double salary;
    
    public Emp(int id, String name, double salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }
    
    public double getSal() {
        return salary;
    }
    
    public void setSal(double salary) {
        this.salary = salary;
    }
}
