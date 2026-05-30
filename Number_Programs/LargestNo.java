package code.java.Number_Programs;
import java.util.Scanner;

public class LargestNo {
    static void find(int a,int b,int c){
        if(a>b && a>c){
            System.out.println("largest is a" + " " + a);
        }
        else if(b>a && b>c){
            System.out.println("largest is b" + " " + b);
        }
        else{
            System.out.println("largest is c" + " " + c);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        LargestNo ln=new LargestNo();
        System.out.println("Enter 1st number;");
        int a = sc.nextInt();
        System.out.println("Enter 2st number;");
        int b = sc.nextInt();
        System.out.println("Enter 3st number;");
        int c = sc.nextInt();

        find(a,b,c);
    }
}
