class Calculator{
    public int add(int a,int b){
        return a+b;
    }

    public double add(double a, double b){
        return a+b;
    }
}

public class MethodOverLoading{
    public static void main(String []args){
        Calculator calc = new Calculator();
        System.out.println(calc.add(5,3));
        System.out.println(calc.add(5.5,4.5));
    }
}