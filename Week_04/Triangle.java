public class Triangle{
    private Line sideA;
    private Line sideB;
    private Line sideC;
    static int count = 0;

    public Triangle() {
        this.sideA = new Line();
        this.sideB = new Line();
        this.sideC = new Line();
        count++;
    }
    public Triangle(Line sideA,Line sideB, Line sideC){
        this.sideA = new Line(sideA);
        this.sideB = new Line(sideB);
        this.sideC = new Line(sideC);
        count++;

    }

    public Triangle(Triangle existingObj ){
        this.sideA = new Line (existingObj.sideA);
        this.sideB = new Line (existingObj.sideB);
        this.sideC = new Line (existingObj.sideC);
        count++;
    }
    public double perimeter(){
        return sideA.getLength() + sideB.getLength() + sideC.getLength();
    }




    public String toString(){
        return "Triangle[Line 1 " +  this.sideA + "Line 2" +  this.sideB + "Line 3" + this.sideC  + "]"; 
    }
    






}