package code.java.Number_Programs;

public class ReverseNumber {
    static void Reverse(int num){
        int rem,reverse=0;
        while(num!=0){
            rem = num % 10;
            reverse = reverse * 10 + rem;
            num = num / 10;

        }
        System.out.println("Reverse number is:" + reverse);
    }

    static void main(String[] args) {
        ReverseNumber r=new ReverseNumber();
        r.Reverse(52445);
    }
}
