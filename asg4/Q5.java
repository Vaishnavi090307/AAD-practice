package asg4;

public class Q5 {
    public static void main(String[] args) {
        int[] a = {1, 2, -3, 4, 5, -10, 6, 7};

        int currentSum = 0;
        int maxSum = Integer.MIN_VALUE;

        for (int i = 0; i < a.length; i++) {
            currentSum = currentSum + a[i];

            if (currentSum > maxSum) {
                maxSum = currentSum;
            }

            if (currentSum < 0) {
                currentSum = 0;
            }
        }

        System.out.println("Maximum subarray sum = " + maxSum);
    }
}
