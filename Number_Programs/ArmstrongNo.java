package code.java.Number_Programs;

public class ArmstrongNo {
    static void check(int num){
        int sum=0,rem;
        int count=0;
        int n=num;
        int temp=num;
        while(num!=0){
            num=num/10;
            ++count;
        }
        while(temp!=0){
            rem=temp%10;
            sum=sum+(int)Math.pow(rem,count);//rem*rem*rem;
            temp=temp/10;
        }
        if(n==sum){
            System.out.println("Amstrong number");
        }
        else{
            System.out.println("not a Amstrong number");
        }
    }

    static void main(String[] args) {
        ArmstrongNo a=new ArmstrongNo();
        a.check(153);
    }
}
