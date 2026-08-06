public class Main{
   public static void main(String[] args) {
       
        Car mehran = new Car(); 
        Car tesla = new Car(40.0f, true, 60.0f); 
        Car cloneCar = new Car(tesla); 

        System.out.println("Total cars created: " + Car.objcount()); 

        mehran.setspeed(10.0f);
        mehran.setfuel(400.0f);
        mehran.setKey(true);

        System.out.println("Default Car Speed: " + mehran.getspeed());
        System.out.println("Default Car Fuel: " + mehran.getfuel());
      
        System.out.println("Starting engine: " + mehran.start()); 

        mehran.drive_fast(50.0f);
        System.out.println("Speed after acceleration: " + mehran.getspeed());


        mehran.drive_slow(20.0f);
        System.out.println("Speed after slowing down: " + mehran.getspeed());


        System.out.println("Turning left. Angle: " + mehran.turnLeft());

        System.out.println("Turning right. Angle: " + mehran.turnRight());


         mehran.brake();
        System.out.println("Speed after applying brakes: " + mehran.getspeed());

        System.out.println("Is engine still active?" + mehran.end());
    

   }



}