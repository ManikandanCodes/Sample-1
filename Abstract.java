abstract class Animal{
    public abstract void sound();
    public void sleep(){
        System.out.println("The Animal Is Sleeping");
    }
}

class Dog extends Animal{
    public void sound(){
        System.out.println("Woof");
    }
}

class Abstract{
    public static void main(String []args){
        Animal dog = new Dog();
        dog.sleep();
        dog.sound();
    }
}