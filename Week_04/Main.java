public class Main{
    public static void main(String[] args) {
     //-----------------Point-------------------
        Point p1 = new Point();
        Point p2 = new Point(5, 10);
        Point p3 = new Point(p2);
        Point p4 = new Point(8,6);
     /*   Point p5 = new Point(2,2);
        Point p6 = new Point (3,3);
        System.out.println(p2.equals(p4));
*/
    //----------------Line----------------------
        Line l1 = new Line();
        Line l2 = new Line(p2, p3);
        Line l3 = new Line(l1);
        Line l4 = new Line (p2,p4);
      /*  Line l5 = new Line(p5,p6);
        Line l6 = new Line (p5,p6);
        boolean x = l4.equals(l2);
        System.out.println(x);
        boolean y = l5.equals(l6);
        System.out.println(y);
        System.out.println(l2.getLength());
        System.out.println(l3.getLength());
        System.err.println(l2.intersection(l4));*/
        System.out.println("Parallel");
        System.out.println(l2.isParallelTo(l4)); 
    //--------------Triangle---------------------
      /*  Triangle t1 = new Triangle();
        Triangle t2 = new Triangle(l2, l3, l4);
        Triangle t3 = new Triangle(t1);

        System.out.println(t2.perimeter());
        System.out.println(t2);
        
    //----------------Vector----------------------
        System.out.println("Vector");
        Vector v1 = new Vector();
        Vector v2 = new Vector(10,12,14);
        Vector v3 = new Vector(v2);
        Vector v4 = new Vector(4,2,8);
        System.out.println(v2.magnitude());
        double result = v2.scalerProduct(v4, 0);
        System.out.println(  "ScalerProduct =  " + result);
        double a =40;
        double b = 100;
        System.out.println(v2);




*/



    }
}