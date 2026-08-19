public class Rational{
    private  int numerator;
    private int denominator;
    static int count = 0;
// null contructor 
    public Rational()
    {
        this.numerator = 1;
        this.denominator = 1;
        count++;
    }
//Prameterized Contructor
    public Rational(int numerator,int denominator){
        this.numerator = numerator;
        this.denominator = denominator;
        reduce();
        count++;
    }
// Copy Contructor
    public Rational (Rational existingObj){
        this.numerator=existingObj.numerator;
        this.denominator = existingObj.denominator;
        reduce();
        count++;
    }
    // Add Two Rational Number
    public Rational sum(Rational right){
        int resultDenominator=this.denominator * right.denominator;
        int resultNumerator = this.numerator* right.denominator + right.numerator*this.denominator; 
        return new Rational(resultNumerator,resultDenominator);
    }

     // Sub Two Rational Number
    public Rational sub(Rational right){
        int resultDenominator=this.denominator * right.denominator;
        int resultNumerator = this.numerator* right.denominator - right.numerator*this.denominator; 
        return new Rational(resultNumerator,resultDenominator);
    }
    //multiply Two Ratinal number
    public Rational mul(Rational right){
        int resultDenominator = this.denominator * right.denominator;
        int resultNumerator = this.numerator * right.numerator;
        return new Rational (resultNumerator,resultDenominator); 
    }
    public Rational div(Rational right){
        int resultNumerator = this.numerator * right.denominator;
        int resultDenominator = this .denominator * right.numerator;
        return new Rational (resultNumerator,resultDenominator);
    }
    
    private void reduce(){
        int smaller;
        int gcd = 1 ;
        if ( this.numerator< this.denominator)
            smaller = this.numerator;
        else 
            smaller = this.denominator;
        for (int div = smaller ; div>=2 ; div--){
            if (this.numerator % div== 0 && this.denominator % div == 0){
                gcd = div;
                break;
            }

        }
        this.numerator = this.numerator/ gcd;
        this. denominator = this.denominator /gcd;
    }
    public String toString(){
        return "numerator " +  this.numerator + "    denominator   " + this.denominator;
    }


}






 




