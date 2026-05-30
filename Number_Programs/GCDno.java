package code.java.Number_Programs;

public class GCDno {
    static void find(int num1,int num2){
        int gcd = 1;
        for (int i = 1; i <= num1 && i <= num2; i++) {
            if (num1 % i == 0 && num2 % i == 0) {
                gcd = i;
            }
        }
        System.out.println("GCD is: " + gcd);
    }

    static void main(String[] args) {
        GCDno gcd=new GCDno();
        gcd.find(124,108);
    }
}
