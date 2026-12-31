public class Circle implements Cloneable {
    private Point center;
    private double radius;

    public Circle(){
        this.center = null;
        this.radius=0;
    }
    // Constructor defining circle by its center point and radius
    public Circle(Point center, double radius) {
        this.center = center;
        this.radius = radius;
    }

    // Getters and Setters
    public Point getCenter() { return center; }
    public void setCenter(Point center) { this.center = center; }

    public double getRadius() { return radius; }
    public void setRadius(double radius) { this.radius = radius; }

    // Math methods
    public double calculateArea() {
        return Math.PI * Math.pow(this.radius, 2);
    }

    public double calculateCircumference() {
        return 2 * Math.PI * this.radius;
    }
public double getXAxisInterceptLength() {
        double distanceToXAxis = Math.abs(center.getY());
        if (distanceToXAxis < radius) {
            return 2 * Math.sqrt(Math.pow(radius, 2) - Math.pow(distanceToXAxis, 2));
        }
        return 0.0;
    }

    public double getYAxisInterceptLength() {
        double distanceToYAxis = Math.abs(center.getX());
        if (distanceToYAxis < radius) {
            return 2 * Math.sqrt(Math.pow(radius, 2) - Math.pow(distanceToYAxis, 2));
        }
        return 0.0;
    }
     /* 
    public Object clone() throws CloneNotSupportedException{
        return super.clone();

    }*/

    public Object clone() throws CloneNotSupportedException{
          Circle Cloned = new Circle();
          Cloned.center = new Point(this.center);
          Cloned.radius = this.radius;
          return Cloned;

    }

}

