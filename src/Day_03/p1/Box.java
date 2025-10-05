package p1;

public class Box {
    private double width;
    private double depth;
    private double height;
    
    public Box(double w, double d, double height) {
        this.width = w;
        this.depth = d;
        this.height = height;
    }
    
    public String getBoxDimensions() {
        return "Box dims are " + this.width + " " + this.depth + " " + this.height;
    }
    
    public double getVolume() {
        return this.width * this.depth * this.height;
    }
    
    public double getWidth() {
        return width;
    }
    
    public void setWidth(double width) {
        this.width = width;
    }
}
