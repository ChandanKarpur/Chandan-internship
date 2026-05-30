package code.java.OopsConcept;

class Car{
    void sound(){
        System.out.println("car makes a sound");
    }
}
class Audi extends Car{
    @Override
    void sound() {
        System.out.println("audi play music");
    }
}
public class MethodOverriding {
    static void main(String[] args) {
        Audi a=new Audi();
        a.sound();
    }
}
