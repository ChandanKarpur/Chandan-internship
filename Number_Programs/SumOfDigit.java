package code.java.Number_Programs;

import java.util.Scanner;

public class SumOfDigit {
    static void find(int n){
        int sum=0;
        int rem;
        while(n!=0){
            rem = n % 10;
            sum = sum + rem;
            n = n / 10;

        }
        System.out.println("sum of digit of a number is:" + sum);
    }

    static void main(String[] args) {
        SumOfDigit s=new SumOfDigit();
        s.find(5624);
    }
}
