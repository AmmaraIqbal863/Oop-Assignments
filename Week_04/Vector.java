public class Vector{
    private double a;
    private double b;
    private double c;

    //Null Contructor
    Vector() {
        this.a=0;
        this.b=0;
        this.c=0;
    }

    //Parametrized Contructor
    Vector(double a, double b, double c) {
        this.a = a;
        this.b = b;
        this.c = c;
    }
    
    //Copy contructor
    Vector (Vector existingObj){
        this.a = existingObj.a;
        this.b = existingObj.b;
        this.c = existingObj.c;
    }
    //MAgnitude of vector
    public double magnitude() {
        return Math.sqrt((a * a) + (b * b) + (c * c));
    }

     // Add
    public Vector add(Vector other) {
        return new Vector(
            this.a + other.a, 
            this.b + other.b, 
            this.c + other.c
        );
    }

    // Sub
    public Vector subtract(Vector other) {
        return new Vector(
            this.a - other.a, 
            this.b - other.b, 
            this.c - other.c
        );
    }
    public double scalerProduct(Vector obj , double angle){
        double mag1 =  this.magnitude();
        double mag2 =  obj.magnitude();
        double angleR = Math.toRadians(angle);
        return mag1*mag2*Math.cos(angleR);

    }
    public String toString(){
        return  "a =  " + a + "b  = " + b + " c  = " + c;
    }


}






