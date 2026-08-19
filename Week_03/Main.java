public class Main{
    public static void main(String[] args) {
        // --------------COMPLEX------------------------- 
        Complex c1=new Complex();
        Complex c2 =new Complex(4,5);
        Complex c3 = c1.add(c2);
        System.out.println(c3);
        Complex c4= new Complex(6,2);
        Complex c5= c4.subt(c2);
        Complex c6= new Complex(c4);
        System.out.println(c5 + " " + c6);

        //---------------------RATONAL------------------------- 
        Rational r1 = new Rational();
        Rational r2 = new Rational(10,5);
        Rational r3 = new Rational(2,4);
        Rational r4 = new Rational(r2);
        System.out.println(r2);
        System.out.println(r3); 
       // Sum 
        Rational sumResult= r1.sum(r2);
        System.out.println( " The sum of r1 and r2    " + sumResult);
        //Subtract
        Rational subResult = r2.sub(r4) ;
        System.out.println(subResult);
        //Multiply
        Rational mulResult = r1.mul(r4);
        System.out.println(mulResult);
        //div
        Rational divResult = mulResult.div(r4);
        System.out.println(divResult);

        // ----------------POINT---------------------------
        System.out.println("POINT");
        Point a = new Point (2,10);
        Point b = new Point (8,4);
        Point c = new Point (10,10); 
        System.out.println(a.distance(b));
        System.out.println(b.distance(c));
        System.out.println(c.distance(a));
        System.out.println(b.getQuadrant());

        //------------------TRIANGLE BY POINT----------------\
        System.out.println("Triangle");
        Triangle t1 = new Triangle();
        Triangle t2 = new Triangle(a, b, c);
        Triangle t3 = new Triangle(t2);
        System.out.println(Triangle.objCount());
        System.out.println(t2.perimeter());
        System.out.println(t2.isRightAngled());
        System.out.println(t2);
        System.out.println(t2.isEquilateral());

        










    }


}