package Day_16.com.app.core;

public class TempWorker extends Worker {
    public TempWorker(double basic) {
        super(basic);
    }
    
    @Override
    public double computeSalary() {
        return getBasic() + 600;
    }
}
