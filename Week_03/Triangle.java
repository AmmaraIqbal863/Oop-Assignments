public class Triangle{
    private Point vertexA;
    private Point vertexB;
    private Point vertexC;
    static int count = 0;

 // Null Contructor
    Triangle(){
        this.vertexA = new Point();
        this.vertexB = new Point();
        this.vertexC = new Point();
        count++;
    }

  //prameterized Constructor
     public Triangle(Point vertexA,Point vertexB,Point vertexC){
        this.vertexA = new Point(vertexA);
        this.vertexB = new Point(vertexB);
        this.vertexC = new Point(vertexC);
        count++;
    }
    //Copy Constructor
    Triangle(Triangle existingObj){
        this.vertexA =  new Point (existingObj.vertexA);
        this.vertexB =  new Point (existingObj.vertexB);
        this.vertexC =  new  Point (existingObj.vertexC);
        count++;
    }
//toString
    public String toString(){
        return "Triangle [P1=" + vertexA + ", P2=" + vertexB + ", P3=" + vertexC + "]";
    }
    //object counter
    public static int objCount(){
        return count;

    }
    //perimeter
    public double perimeter(){
        double sideA = vertexA.distance(vertexB);
        double sideB = vertexB.distance(vertexC);
        double sideC = vertexC.distance(vertexA);
        return sideA + sideB + sideC;
    }
    public boolean isRightAngled()
     {
            double sideA = vertexA.distance(vertexB);
            double sideB = vertexB.distance(vertexC);
            double sideC = vertexC.distance(vertexA);
            double a2= sideA * sideA;
            double b2= sideB * sideB;
            double c2= sideC * sideC;

        return (a2 == b2 +c2 ) || (b2 == a2 +c2) || (c2 == b2 +a2) ;
     }
     /**
 * Purpose: This method checks if the triangle is equilateral (all three sides are equal).
 */
    public boolean isEquilateral() {
        double a = vertexA.distance(vertexB);
        double b = vertexB.distance(vertexC);
        double c = vertexC.distance(vertexA);
    
    return Math.abs(a - b) < 1e-5 && Math.abs(b - c) < 1e-5;
}


}