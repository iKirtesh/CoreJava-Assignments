package Day_16.com.app.tester;

import Day_16.com.app.core.*;
import java.util.Scanner;

public class TestEmp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Testing Employee Hierarchy\n");
        
        // Test Worker hierarchy
        System.out.println("--- Worker Hierarchy ---");
        Worker worker = new Worker(10000);
        System.out.println("Basic Worker salary: " + worker.computeSalary());
        
        PermanentWorker permWorker = new PermanentWorker(12000);
        System.out.println("Permanent Worker salary: " + permWorker.computeSalary());
        
        TempWorker tempWorker = new TempWorker(8000);
        System.out.println("Temporary Worker salary: " + tempWorker.computeSalary());
        
        // Test Manager hierarchy
        System.out.println("\n--- Manager Hierarchy ---");
        Mgr manager = new Mgr(20000);
        System.out.println("Manager salary: " + manager.computeSalary());
        
        HRMgr hrManager = new HRMgr(25000);
        System.out.println("HR Manager salary: " + hrManager.computeSalary());
        
        SalesMgr salesManager = new SalesMgr(22000);
        System.out.println("Sales Manager salary: " + salesManager.computeSalary());
        
        // Demonstrate polymorphism
        System.out.println("\n--- Polymorphism Example ---");
        Emp[] employees = {
            worker, permWorker, tempWorker,
            manager, hrManager, salesManager
        };
        
        for (Emp emp : employees) {
            System.out.printf("%-20s: %.2f\n", 
                emp.getClass().getSimpleName(), 
                emp.computeSalary());
        }
        
        sc.close();
    }
}
