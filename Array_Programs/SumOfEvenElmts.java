package code.java.Array_Programs;

public class SumOfEvenElmts {
    static int evenSum(int[] arr) {
        int sum = 0;

        for(int n : arr) {
            if(n % 2 == 0)
                sum = sum + n;
        }

        return sum;
    }

    public static void main(String[] args) {
        int[] arr = {1,2,3,4,5,6};
        System.out.println("Even Sum = " + evenSum(arr));
    }
}
