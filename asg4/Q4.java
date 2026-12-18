package asg4;

public class Q4 {
    public static void main(String[] args) {
        int[] a = {1, 2, 3, 1, 1, 4, 5, 6, 5};
        int sum = 0;
        for (int i = 0; i < a.length; i++) {
            boolean found = false;
            for (int j = 0; j < i; j++) {
                if (a[i] == a[j]) {
                    found = true;
                    break;
                }
            }
            if (!found) {
                sum = sum + a[i];
            }
        }
        System.out.println("Sum of distinct elements = " + sum);
    }
}
