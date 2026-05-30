package code.java.Number_Programs;

public class PalindromeNo {
    static void Check(int n){
        int rem, temp, reverse = 0;
        temp = n;
        while (n != 0) {
            rem = n % 10;
            reverse = reverse * 10 + rem;
            n = n / 10;
        }
        if (temp == reverse) {
            System.out.println("Number is palindrome");
        } else {
            System.out.println("not a palindrome");
        }
    }

    static void main(String[] args) {
        PalindromeNo p=new PalindromeNo();
        p.Check(121);
    }
}
