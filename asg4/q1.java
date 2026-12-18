package asg4;
import java.util.*;
class q1 {
    public static void main(String[] args) {
        int[] a = {1, 2, 4, 5};
        int n = a.length + 1;
        int sum = n * (n + 1) / 2;
        int actual = 0;
        for (int i = 0; i < a.length; i++) {
            actual = actual + a[i];
        }
        int missing = sum - actual;
        System.out.println("Missing number = " + missing);
    }
}
