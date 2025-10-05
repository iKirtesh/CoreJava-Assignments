package Day_02;

public class Point2D {
    private int x;
    private int y;
    
    // 4.1 Parameterized constructor
    public Point2D(int x, int y) {
        this.x = x;
        this.y = y;
    }
    
    // 4.2 Show method to return point's coordinates
    public String show() {
        return "Point (" + x + ", " + y + ")";
    }
    
    // 4.3 Check if two points are equal
    public boolean isEqual(Point2D otherPoint) {
        return this.x == otherPoint.x && this.y == otherPoint.y;
    }
    
    // 4.4 Calculate distance between two points
    public double calculateDistance(Point2D otherPoint) {
        int xDiff = this.x - otherPoint.x;
        int yDiff = this.y - otherPoint.y;
        return Math.sqrt(xDiff * xDiff + yDiff * yDiff);
    }
    
    // Getters for x and y
    public int getX() {
        return x;
    }
    
    public int getY() {
        return y;
    }
}
