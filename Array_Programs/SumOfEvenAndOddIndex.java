package code.java.Array_Programs;

public class SumOfEvenAndOddIndex {
    static void indexSum(int[] arr) {
        int evenSum = 0, oddSum = 0;

        for(int i = 0; i < arr.length; i++) {
            if(i % 2 == 0)
                evenSum = evenSum + arr[i];
            else
                oddSum = oddSum + arr[i];
        }

        System.out.println("Even Index Sum = " + evenSum);
        System.out.println("Odd Index Sum = " + oddSum);
    }

    public static void main(String[] args) {
        int[] arr = {1,2,3,4,5,6};
        indexSum(arr);
    }
}
