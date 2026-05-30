package code.java.Number_Programs;

public class CountNoOfDigit {
    static void Count(int num){
        int count = 0;
        while(num!=0){
            num = num/10;
            count++;
        }
        System.out.println("Number of digits is:" + count);
    }
    static void main(String[] args) {
       CountNoOfDigit c=new CountNoOfDigit();
       c.Count(26514852);
    }
}
