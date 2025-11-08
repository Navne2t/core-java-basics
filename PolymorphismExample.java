// Polymorphism = same method name behaves differently based on context.
// Two types:

// Compile-time (method overloading)

// Runtime (method overriding)
//Example1
class Calculator{
    // Compile-time polymorphism (Overloading)
    int add(int a ,int b){
        return a+b;
    }
    double add(double a,double b){
        return a+b;
    }
    int add(int a, int b,int c){
        return a+b+c;
    }
}
class Animal{
   
    void sound(){
        System.out.println("animals make different sound");
    }
}
class Cat extends Animal{
     // Runtime (method overriding)
    void sound(){
        System.out.println("Mew..");
    }
}
public class PolymorphismExample {
    public static void main(String args[]){
        Calculator c =new Calculator();
        System.out.println(c.add(2,4));
        System.out.println(c.add(2,4,8));
        System.out.println(c.add(2.1,4.5));

        Cat c1= new Cat();
        c1.sound();
        Animal c2= new Cat();
        c2.sound();
        Animal c3= new Animal();
        c3.sound();
    }
}
