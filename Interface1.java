interface Animal{
    void makeSound();
    void eat();
}

class Dog implements Animal{
    public void makeSound(){
        System.out.println("Dog Bark");
    }

    public void eat(){
        System.out.println("Dog eat Bones");
    }
}

class Cat implements Animal{
    public void makeSound(){
        System.out.println("Meow");
    }
    public void eat(){
        System.out.println("Cat drink a Milk");
    }
}

public class Interface1{
    public static void main(String []args){
        Animal dog = new Dog();
        Animal cat = new Cat();
        dog.makeSound();
        dog.eat();
        cat.makeSound();
        cat.eat();
    }
}