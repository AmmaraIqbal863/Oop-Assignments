public class Main{
    public static void main(String[] args) throws CloneNotSupportedException {
        Point center = new Point(3, 4); 
        Circle circle = new Circle(center, 5); 
        Circle a =  (Circle)circle.clone();

        double interceptLengthX = circle.getXAxisInterceptLength();
        System.out.println(" X axis Intercept Length: " + interceptLengthX);

        double interceptLengthY = circle.getYAxisInterceptLength();
        System.out.println(" Y axis Intercept Length "  + interceptLengthY);




        }}