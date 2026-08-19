public class Complex{
    private double real;
    private double imaginary;
    static int count =0;
    //null contructor
    public Complex() {
        this.real=0;
        this.imaginary = 0;
        count++;

    }
    //Prametrized Contructor
    public Complex(double real,double imaginary){
        this.real=real;
        this.imaginary = imaginary;
        count++;
    }
    //Copy Contructor
    public Complex(Complex existingObj)
    {
        this.real= existingObj.real;
        this.imaginary = existingObj.imaginary;
        count++;

    }
    //Add two complex number
    public Complex add(Complex existingobj){
        return new Complex(this.real + existingobj.real , this.imaginary +existingobj.imaginary );
    }
        //Subt two complex number
    public Complex subt(Complex existingobj){
        return new Complex(this.real - existingobj.real , this.imaginary - existingobj.imaginary );
    }
    // tostring 
    public String toString(){
        return "( real  " + real + "imaginary  " + imaginary + ")";

    }



}