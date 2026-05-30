package code.java.Number_Programs;

public class SpyNo {
    static void check(int num){
        int sum = 0;
        int product = 1;
        int temp = num;

        while (temp > 0) {
            int rem = temp % 10;
            sum = sum + rem;
            product = product * rem;
            temp = temp / 10;
        }
        if (sum == product) {
            System.out.println(num + " is a Spy Number");
        } else {
            System.out.println(num + " is not a Spy Number");
        }
    }

    static void main(String[] args) {
        SpyNo s=new SpyNo();
        s.check(123);
    }
}
