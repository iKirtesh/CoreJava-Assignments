package Day_16.com.app.core;

public class PermanentWorker extends Worker {
    public PermanentWorker(double basic) {
        super(basic);
    }
    
    @Override
    public double computeSalary() {
        return getBasic() + 700;
    }
}
