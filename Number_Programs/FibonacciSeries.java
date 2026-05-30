package code.java.Number_Programs;

public class FibonacciSeries {
    static void print(int n){
        if(n<=0){
            System.out.println(n);
        }
        if(n==1){
            System.out.println(0);
        }
        int start=0,end=1;
        for(int i=1;i<=n;i++){
            System.out.println(start);
            int temp=start+end;
            start=end;
            end=temp;
        }
    }

    static void main(String[] args) {
        FibonacciSeries fs=new FibonacciSeries();
        fs.print(10);
    }
}
