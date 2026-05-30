package code.java.Number_Programs;

public class NeonNo {
    static void check(int num){
        int square = num * num;
        int sum = 0;

        while (square > 0) {
            int rem = square % 10;
            sum = sum + rem;
            square = square / 10;
        }

        if (sum == num) {
            System.out.println(num + " is a Neon Number");
        } else {
            System.out.println(num + " is not a Neon Number");
        }
    }

    static void main(String[] args) {
        NeonNo n=new NeonNo();
        n.check(9);
    }
}
