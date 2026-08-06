class Car{
    private float speed;
    private boolean key;
    private  float fuel;
    private int angle;
    private boolean isEngineOn;
    private static int count=0;
    //null contructor
    Car(){
        this.speed=0;
        this.fuel=500;
        count++;
    }
    //prametrized contructor
    Car(float speed, boolean key, float fuel) {
        this.speed = speed;
        this.key = key;
        this.fuel = fuel;
        count++;

    }
    //copy contructor
    Car(Car existingCar){
        this.speed= existingCar.speed;
        this.key = existingCar.key;
        this.fuel = existingCar.fuel;
        count++;
    }
    // object count method
    public static  int objcount(){

        return count;
    }
    //Start Method
    public boolean start(){
        if( this.key)
           return isEngineOn= true;
        else
           return  isEngineOn =false;

        
    }
    //setter
   
    public void setspeed(float speed){
        this.speed=speed;
    }
    public void setfuel(float fuel){
        this.fuel=fuel;
    }
    public void setKey(boolean key  ){
        this.key=key;
    }
    public float getspeed(){
        return this.speed;
    }
    //getter
    public float getfuel(){
        return this.fuel;
    }
    public boolean getKey(){
        return this.key;
    }
                                              //End method
    public boolean end(){
       if(this.key)
           return  isEngineOn=false;
       else 
         return isEngineOn=true;}
    
    public void drive_fast(float increase){
    
        this.speed = this.speed + increase; 
    }
    public void drive_slow(float decrease){

        this.speed = this.speed - decrease;
    }
    public void brake(){
        if(isEngineOn)
        this.speed=0;
    }
    public int turnLeft() {
        this.angle = (this.angle + 90) % 360;
        return this.angle;
    }

    // Turn Right
    public int turnRight() {
        this.angle = (this.angle - 90 + 360) % 360;
        return this.angle;
    }

}