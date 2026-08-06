class  Triangle{
     private double SideA;
     private double SideB;
     private double SideC;

      private static int count = 0;

    public Triangle() {
         this.SideA = this.SideB = this.SideC =10;
         count++;

    }
    public Triangle(double Side){
        this.SideA = this.SideB = this.SideC = Side;
        count++;
    }
     
    public Triangle(double x ,double y){
        this.SideA = x;
        this.SideB = x;
        this.SideC = y;
        count++;
    }

    public Triangle(double x,double y,double z){
        this.SideA = x;
        this.SideB = y;
        this.SideC = z;
        count++;


    }
    public Triangle( Triangle exTriangle){
        this.SideA = exTriangle.SideA;
        this.SideB = exTriangle.SideB;
        this.SideC = exTriangle.SideC;
        count++;

    }
     public static int objCount(){
        return count;
     } 

     public double perimeter(){
        return SideA + SideB + SideC;

     }
     public boolean isRightAngled()
     {
            double a2= SideA * SideA;
            double b2= SideB * SideB;
            double c2= SideC * SideC;

        return (a2 == b2 +c2 ) || (b2 == a2 +c2) || (c2 == b2 +a2) ;
     }
     public String toString(){
         return "Triangle[SideA = " + SideA + "SideB  = " + SideB + "SideC  = " + SideC + "]";

     }

}