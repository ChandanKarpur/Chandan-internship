package code.java.Array_Programs;

public class SumOfArrayElements {
    static int sum(int[] arr) {
        int sum = 0;

        for(int n : arr)
            sum = sum + n;

        return sum;
    }

    public static void main(String[] args) {
        int[] arr = {1,2,3,4,5,6};
        System.out.println("Sum = " + sum(arr));
    }
}
