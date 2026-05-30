package code.java.Number_Programs;

import java.util.Scanner;

public class SwapUsingThird {
    static void Swap(int a,int b){
        int temp;
        temp = a;
        a = b;
        b = temp;

        System.out.println("\nAfter Swapping:");
        System.out.println("a = " + a);
        System.out.println("b = " + b);
    }

    static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        SwapUsingThird obj=new SwapUsingThird();
        System.out.println("Enter 1st number;");
        int a = sc.nextInt();
        System.out.println("Enter 2st number;");
        int b = sc.nextInt();

        Swap(a,b);
    }
}
