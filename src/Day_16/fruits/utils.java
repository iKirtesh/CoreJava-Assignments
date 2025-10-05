package Day_16.fruits;

import java.util.List;

public interface utils {
    static <T extends Fruit> void displayTaste(List<T> fruits) {
        for (T fruit : fruits) {
            fruit.taste();
        }
    }
}
