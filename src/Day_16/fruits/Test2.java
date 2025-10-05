package Day_16.fruits;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Vector;

public class Test2 {
    public static void main(String[] args) {
        // Create a list of Apples using ArrayList
        List<Apple> apples = new ArrayList<>();
        apples.add(new Apple());
        apples.add(new Apple());
        apples.add(new Apple());
        utils.displayTaste(apples);
        
        // Create a list of Mangos using Vector
        List<Mango> mango = new Vector<>();
        mango.add(new Mango());
        mango.add(new Kesar());
        mango.add(new Alphonso());
        utils.displayTaste(mango);
        
        // Create a list of Oranges using LinkedList
        List<Orange> oranges = new LinkedList<>();
        oranges.add(new Orange());
        oranges.add(new Orange());
        oranges.add(new Orange());
        utils.displayTaste(oranges);
    }
}
