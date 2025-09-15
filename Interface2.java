interface Vehicle{
    void start();
    void stop();
}

class Car implements Vehicle{
    public void start(){
        System.out.println("Car Has Started");
    }

    public void stop(){
           System.out.println("Car has Stop");
    }
}

class Bike implements Vehicle{
    public void start(){
           System.out.println("Bike Has Started");
    }

    public void stop(){
           System.out.println("Bike Has Stopped");
    }
}

public class Interface2{
    public static void main(String []args){
        Vehicle car = new Car();
        Vehicle bike = new Bike();

        car.start();
        car.stop();

        bike.start();
        bike.stop();
    }
}