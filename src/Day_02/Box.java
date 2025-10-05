package Day_02;

public class Box {
    private int length, width, height;
    
    public Box(int l, int w, int h) {
        this.length = l;
        this.width = w;
        this.height = h;
    }
    
    // Increment dimensions by 1
    public void increment() {
        this.length++;
        this.width++;
        this.height++;
    }
}
