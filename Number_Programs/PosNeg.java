package code.java.Number_Programs;

public class PosNeg {
    static void check(int no){
        if(no>0){
            System.out.println("the number is positive number");
        }else if(no<0){
            System.out.println("the number is negtive number");
        }else{
            System.out.println("the number is zero");
        }
    }

    public static void main(String[] args) {
        PosNeg obj= new PosNeg();
        obj.check(124);
    }
}
