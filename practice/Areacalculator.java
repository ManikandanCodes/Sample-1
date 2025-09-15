package practice;

abstract class Shape{
    public abstract double calculateArea();
}

class Circle extends Shape{
    private double radius;
    public Circle(double radius){
        this.radius = radius;
    }

    @Override
    public double calculateArea(){
        return Math.PI*radius*radius;
    }
}

class Reactangle extends Shape{
    private double length;
    private double width;

    public Reactangle(double length, double width){
        this.length = length;
        this.width= width;
    }

    @Override
    public double calculateArea(){
        return length*width;
    }
}
public class Areacalculator {
    public static void main(String[] args) {
        Shape circle = new Circle(5.0);
        Shape rectangle = new Reactangle(4.0,6.0);
        double ans1 = circle.calculateArea();
        double ans2 = rectangle.calculateArea();
        System.out.println("Arae of Circle: "+ans1);
        System.out.println("Arae of Reactangle: "+ans2);
    }
}
