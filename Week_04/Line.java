public class Line{
    private Point start;
    private Point end;
    static int count = 0;

    public Line() {
        this.start = new Point();
        this.end = new Point();
        count++;
    }
    
    public Line(Point start, Point end ){
        this.start = new Point(start);
        this.end = new Point (end);
        count++;
    }
    public Line(Line existingObj){
        this.start = new Point(existingObj.start);
        this.end = new Point(existingObj.end);
        count++;
    }
     public Point getStart() {
        return start;
    }

    public void setStart(Point start) {
        this.start = start;
    }

    public Point getEnd() {
        return end;
    }

    public void setEnd(Point end) {
        this.end = end;
    }

    public Point intersection(Line other) {
        //line 1
        double a1 = this.end.getY() - this.start.getY();
        double b1 = this.start.getX() - this.end.getX();
        double c1 = a1 * this.start.getX() + b1 * this.start.getY();

        //liine 2
        double a2 = other.end.getY() - other.end.getY(); 
        double b2 = other.start.getX() - other.end.getX();
        double c2 = a2 * other.start.getX() + b2 * other.start.getY();

        double determinant = a1 * b2 - a2 * b1;

        if (determinant == 0) {
            return null; // Lines parallel hain
        } else {

            double x = (b2 * c1 - b1 * c2) / determinant;
            double y = (a1 * c2 - a2 * c1) / determinant;
            return new Point(x, y);
        }
    }
      public boolean isParallelTo(Line other) {
        double dx1 = this.end.getX() - this.start.getX();
        double dy1 = this.end.getY() - this.start.getY();
        double dx2 = other.end.getX() - other.start.getX();
        double dy2 = other.end.getY() - other.start.getY();
        double determinant = (dx1 * dy2) - (dy1 * dx2);
        double epsilon = 0.000001;
        return Math.abs(determinant) < epsilon;
    }

    public double getLength(){
        return start.distance(end);
    }
    public String toString(){

        return "line[ point 1" +  this.start + "Point 2" + this.end ;
    }  
    public boolean equals(Object obj) {
    if (this == obj) {
        return true;
    }
    if (obj == null || getClass() != obj.getClass()) {
        return false;
    }
    Line other = (Line) obj;
    return this.start.equals(other.start) && this.end.equals(other.end);
} 



}