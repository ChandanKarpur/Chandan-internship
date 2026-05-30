package code.java.Number_Programs;

public class DuckNo {
    static void check(int num) {
        int temp = num;
        boolean isDuck = false;

        while (temp > 0) {
            int rem = temp % 10;
            if (rem == 0) {
                isDuck = true;
                break;
            }
            temp = temp / 10;
        }
        if (isDuck) {
            System.out.println(num + " is a Duck Number");
        } else {
            System.out.println(num + " is not a Duck Number");
        }
    }

    static void main(String[] args) {
        DuckNo d=new DuckNo();
        d.check(104);
    }
}
