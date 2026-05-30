package code.java.Number_Programs;

public class PerfectNo {
    static void check(int num){
        int sum = 0;
        for (int i = 1; i < num; i++) {
            if (num % i == 0) {
                sum = sum + i;
            }
        }

        if (sum == num) {
            System.out.println(num + " is a Perfect Number");
        } else {
            System.out.println(num + " is not a Perfect Number");
        }
    }

    static void main(String[] args) {
        PerfectNo p=new PerfectNo();
        p.check(28);
    }
}

//proper divisor of 28 is 1+2+4+7+14=28
//6,496,8128,etc