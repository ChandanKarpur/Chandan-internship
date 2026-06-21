package code.java.Array_Programs;

public class OddElements {
    static void oddElements(int[] arr) {
        for(int i = 1;i <= arr.length ; i++) {
            if(i % 2 != 0)
                System.out.print(i + " ");
        }
    }

    public static void main(String[] args) {
        int[] arr = {1,2,3,4,5,6};
        oddElements(arr);
    }
}
