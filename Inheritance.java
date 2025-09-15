class Vehicle {
    void start(){
        System.out.println("Vehicle is Strated");
    }
}

class Car extends Vehicle{
    void drive(){
        System.out.println("Driving a Car");
    }
}

public class Inheritance{
    public static void main(String []args){
        Car mycar = new Car();
        mycar = new Car();
        mycar.start();
        mycar.drive();

    }
}