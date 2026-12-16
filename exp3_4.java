import java.util.Scanner;

public class exp3_4 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);

        int n, i, min, count;

        System.out.print("Enter number of elements: ");
        n = sc.nextInt();

        int a[] = new int[n];

        System.out.println("Enter elements:");
        for (i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }

        int iteration = 1;

        while (true) {
            min = Integer.MAX_VALUE;

            for (i = 0; i < n; i++) {
                if (a[i] > 0 && a[i] < min) {
                    min = a[i];
                }
            }

            if (min == Integer.MAX_VALUE) {
                break;
            }

            count = 0;

            for (i = 0; i < n; i++) {
                if (a[i] > 0) {
                    a[i] = a[i] - min;
                }

                if (a[i] > 0) {
                    count++;
                }
            }

            System.out.println("After Iteration " + iteration + " : " + count);
            iteration++;
        }
    }
}
