package code.java.Number_Programs;

public class PrintPrime {
    static void print(int n){
        for(int i=2;i<=n;i++){
            int count=0;
            for(int j=1;j<=i;j++){
                if(i%j==0){
                    count++;
                }
            }
            if(count==2){
                System.out.println(i + " ");
            }
        }
    }

    static void main(String[] args) {
        PrintPrime pp=new PrintPrime();
        pp.print(50);
    }
}
