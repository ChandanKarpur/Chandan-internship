package code.java.Number_Programs;

public class EvenOdd {
    static void Check(int num){
        if(num%2==0){
            System.out.println("the number is even");
        }
        else{
            System.out.println("the number is odd");
        }
    }

    static void main(String[] args) {
        EvenOdd obj= new EvenOdd();
        obj.Check(50);
    }
}
