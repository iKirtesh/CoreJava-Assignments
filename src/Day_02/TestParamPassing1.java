package Day_02;

public class TestParamPassing1 {
    public static void main(String[] args) {
        TestParamPassing1 ref = new TestParamPassing1();
        Emp e1 = new Emp(1, "aa", 1000);
        
        System.out.println("orig sal before = " + e1.getSal());  // 1000
        
        // Passing primitive value (copy of salary)
        ref.testMe(e1.getSal(), 100);
        
        // Original object's salary remains unchanged
        System.out.println("in main, after update = " + e1.getSal());  // 1000
    }

    void testMe(double sal, double inc) {
        // Modifying local copy, doesn't affect original
        sal += inc;
        System.out.println("in method sal = " + sal);  // 1100
    }
}
