public class Point{
        private double x;
        private double y;

  //Null Contructor
    
        Point(){
        this.x = 0;
        this.y = 0;
        }

 // Prameterized Contructor

        Point(double x,double y){
            this.x = x;
            this.y = y;
        }
 
 //Copy Constructor

        Point(Point existingObj){
            this.x = existingObj.x;
            this.y = existingObj.y;
        }

        

        //getter and setter
        public double getX() {
        return x;
         }

    public double getY() {
        return y;
         }

    public void setX(double x) {
        this.x = x;
        }

    public void setY(double y) {
        this.y = y;
        }



  //toString
        
        public String toString(){
            return "( x = " + this.x + "y = " + this.y + ")"; 
        }
        
    // Display 

        public void Show(){
            System.out.println(this.x);
            System.out.println(this.y);
        }

        // void method to add values in x and y
        public void add(double x , double y){
            this.x = this.x + x;
            this.y = this.y + y;
        }

        // New pointer method
        public Point add1(double x,double y){
            double newx = this.x + x;
            double newy = this.y + y;
            return  new Point(newx,newy);
        }

        //add other Point values by copying object
        public Point add2(Point existingobj){
            double newX = this.x + existingobj.x;
            double newY = this.y + existingobj.y;
            return new Point (newX,newY);
        }

        //add other points value by passing two point object in argument list
        public Point add3(Point first, Point second){
            double newX = this.x + first.x + second.x;
            double newY =  this.y + first.y + second.y;
            return new Point(newX,newY);
        }
        // subtracton of points
        public Point subt(Point existingObj){
            double newX = this.x - existingObj.x;
            double newY = this.y - existingObj.y;
            return new Point(newX,newY);
        }
        //distance
        public double distance(Point existingObj){
            return Math.sqrt(Math.pow(this.x-existingObj.x, 2) + Math.pow(this.y-existingObj.y, 2));
        }
        public boolean equals(Object obj) {
        if (this == obj) {
        return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
        return false;
        }
        Point other = (Point) obj;
        return this.x == other.x && this.y == other.y;
        }
    }