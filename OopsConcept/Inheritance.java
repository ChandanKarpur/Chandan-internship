package code.java.OopsConcept;

class Test{
    void wish(){
        System.out.println("Happy Diwali");
    }
}
class Animal extends Test{
    void eat(){
        System.out.println("the animal is eating meat");
    }
    void sound(){
        System.out.println("the animal is brakes");
    }
}

public class Inheritance {
    static void main(String[] args) {
        Test t=new Test();
        Animal a=new Animal();
        t.wish();
        a.eat();
        a.sound();
    }
}
