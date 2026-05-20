package code.java;

public class SwapWithoutUsingThird {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int a = 10;
        int b = 20;

        a = a + b;
        b = a - b;
        a = a - b;

        System.out.println("\nAfter Swapping:");
        System.out.println("a = " + a);
        System.out.println("b = " + b);
	}

}
