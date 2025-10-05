package Day_02;



public class Assignment {
    public static void main(String[] args) {
        Tank t1 = new Tank(10);
        Tank t2 = new Tank(20);
        
        System.out.println("1: t1.level: " + t1.getLevel() + 
                         ", t2.level: " + t2.getLevel());  // 10, 20
        
        t1 = t2;  // t1 now points to the same object as t2
        
        System.out.println("2: t1.level: " + t1.getLevel() + 
                         ", t2.level: " + t2.getLevel());  // 20, 20
        
        t1.setLevel(27);  // Modifies the object both t1 and t2 point to
        
        System.out.println("3: t1.level: " + t1.getLevel() + 
                         ", t2.level: " + t2.getLevel());  // 27, 27
        
        t2.setLevel(t1.getLevel() + 10);  // Modifies the same object
        
        System.out.println("4: t1.level: " + t1.getLevel() + 
                         ", t2.level: " + t2.getLevel());  // 37, 37
        
        // The original Tank object that t1 was pointing to (with level=10)
        // is now eligible for garbage collection as there are no references to it
    }
}
