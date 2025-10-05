package Day_16.com.app.core;

public class Worker extends Emp {
    public Worker(double basic) {
        super(basic);
    }
    
    @Override
    public double computeSalary() {
        return getBasic() + 500;
    }
}
