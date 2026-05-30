package code.java.Number_Programs;

public class FactorialNo {
    static void find(int num){
        int fact =1;
        for(int i=1;i<=num;i++){
            fact = fact * i;
        }
        System.out.println("the factorial is :" +fact);
    }

    static void main(String[] args) {
        FactorialNo fn=new FactorialNo();
        fn.find(5);
    }
}
