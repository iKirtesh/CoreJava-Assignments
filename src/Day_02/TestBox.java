package Day_02;

public class TestBox {
    public static void main(String[] args) {
        // First object created
        Box b1 = new Box(1, 2, 3);
        b1.increment();  // Incrementing dimensions
        
        // b2 refers to the same object as b1
        Box b2 = b1;
        
        // New object created, b1 now points to it
        // Previous object (1,2,3) is now only referenced by b2
        b1 = new Box(3, 4, 5);
        
        // b3 points to the same object as b1 (3,4,5)
        Box b3 = b1;
        
        // b2 now points to a new object (4,5,6)
        // The object (1,2,3) is now eligible for garbage collection
        // as there are no references to it anymore
        b2 = new Box(4, 5, 6);
        
        System.out.println("Program completed. Check memory diagram for object references.");
    }
}
