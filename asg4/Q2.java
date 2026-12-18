
package asg4;

public class Q2 {
    public static void main(String[] args) {
        int[] a = {4, 2, 8, 1, 9};
        int minDiff = a[1] - a[0];
        int maxDiff = a[1] - a[0];
        int min1 = a[0], min2 = a[1];
        int max1 = a[0], max2 = a[1];
        for (int i = 0; i < a.length; i++) {
            for (int j = i + 1; j < a.length; j++) {
                int diff = Math.abs(a[i] - a[j]);
                if (diff < minDiff) {
                    minDiff = diff;
                    min1 = a[i];
                    min2 = a[j];
                }
                if (diff > maxDiff) {
                    maxDiff = diff;
                    max1 = a[i];
                    max2 = a[j];
                }
            }
        }
        System.out.println("Minimum difference pair: " + min1 + ", " + min2);
        System.out.println("Minimum difference: " + minDiff);
        System.out.println("Maximum difference pair: " + max1 + ", " + max2);
        System.out.println("Maximum difference: " + maxDiff);
    }
}
