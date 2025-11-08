//Encapsulation = binding data and methods together inside a class while keeping data private.
//It uses private fields + public getters/setters to control access.
class Student {
    private String name;
    private int age;

    //constructor
    //to give default value dene ke liye 

    //setter
    public void setName(String name){
        this.name=name;
    }
    public void setAge(int age){
        this.age=age;
    }

    //getter
    public String getName(){
        return name;
    }
    public int getAge(){
        return age;
    }
}
public class EncapsulationExample {
    public static void main(String args[]){
    Student s1 = new Student();
        s1.setName("Navneet");
        s1.setAge(23);

    System.out.println("Student name is "+s1.getName());
    System.out.println("and "+s1.getName()+" age is "+s1.getAge());
    }
}