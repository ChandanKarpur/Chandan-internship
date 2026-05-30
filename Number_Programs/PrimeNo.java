package code.java.Number_Programs;

public class PrimeNo {
    static void check(int num){
        int count=0;
        for(int i=1;i<=num;i++) {
            if (num % i == 0) {
                count++;
            }
        }
        if(count==2){
            System.out.println("number is a prime number");
        }
        else{
            System.out.println("number is not a prime number");
        }
    }

    static void main(String[] args) {
        PrimeNo p=new PrimeNo();
        p.check(19);
    }
}
