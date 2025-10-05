package Day_02;

public class TestParamPassing2 {
    public static void main(String[] args) {
        TestParamPassing2 ref = new TestParamPassing2();
        Emp e1 = new Emp(1, "aa", 1000);
        
        System.out.println("orig sal before = " + e1.getSal());  // 1000
        
        // Passing object reference
        ref.testMe(e1, 100);
        
        // Original object's salary is modified
        System.out.println("in main, after update = " + e1.getSal());  // 1100
    }
    
    void testMe(Emp e, double inc) {
        // Modifying the object through reference
        e.setSal(e.getSal() + inc);
        System.out.println("in method sal = " + e.getSal());  // 1100
    }
}
