class Student{
    private String name;
    private int age;

    public void setName(String newName){
        name = newName;
    }

    public String getName(){
        return name;
    }

    public void setAge(int newAge){
        if(newAge>0){
            age = newAge;
        }
    }

    public int getAge(){
        return age;
    }
}

public class Encapsulation{
    public static void main(String []args){
        Student s = new Student();
        s.setName("Mani");
        s.setAge(23);
        System.out.println("Student Name: "+s.getName());
        System.out.println("Student Age: "+s.getAge());
    }
}