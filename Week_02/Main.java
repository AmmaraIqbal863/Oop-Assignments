public class Main{
    public static void main(String[] args){
        Triangle t1= new Triangle();
        Triangle t2= new Triangle(43);
        Triangle t3= new Triangle( 67,43);
        Triangle t4= new Triangle(34, 54, 98);
        Triangle t5= new Triangle(t4);
         System.out.println(t1.perimeter());
        System.out.println(t4.isRightAngled());
        System.out.println(Triangle.objCount());
        System.out.println(t2);



        
    }







}