package code.java.Number_Programs;

public class StrongNo {
    static void check(int n){
        int temp = n;
        int sum = 0;

        while (temp > 0) {
            int rem = temp % 10;
            int fact = 1;
            for (int i = 1; i <= rem; i++) {
                fact = fact * i;
            }
            sum = sum + fact;
            temp = temp / 10;
        }

        if (sum == n) {
            System.out.println(n + " is a Strong Number");
        } else {
            System.out.println(n + " is not a Strong Number");
        }
    }

    static void main(String[] args) {
        StrongNo s=new StrongNo();
        s.check(145);
    }
}
//1!=1
//4!=24
//5!=120
// 1+24+120=145