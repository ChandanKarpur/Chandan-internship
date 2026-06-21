package code.java.Array_Programs;

public class OddIIndexValues {
    static void oddIndex(int[] arr) {
        for(int i = 1; i < arr.length; i = i + 2)
            System.out.print(arr[i] + " ");
    }

    public static void main(String[] args) {
        int[] arr = {1,2,3,4,5,6};
        oddIndex(arr);
    }
}
