package Day_16.com.app.core;

public class SalesMgr extends Mgr {
    public SalesMgr(double basic) {
        super(basic);
    }
    
    @Override
    public double computeSalary() {
        return getBasic() + 2000;
    }
}
