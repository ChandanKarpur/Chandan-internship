package code.java.OopsConcept;
abstract class Xyz {
    void sleep() {
        System.out.println("animal is sleeping");
    }
}
    class Dog extends Xyz {
        void sound() {
            System.out.println("animal is brakes");
        }
    }

        public class AbstractClass {
            static void main(String[] args) {
                Dog d = new Dog();
                d.sound();
                d.sleep();
            }
        }
