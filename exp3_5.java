import java.util.Arrays;
import java.util.Scanner;

public class exp3_5 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);

        int m, n;

        System.out.print("Enter size of first array: ");
        m = sc.nextInt();

        int a[] = new int[m];

        System.out.println("Enter first sorted array:");
        for (int i = 0; i < m; i++) {
            a[i] = sc.nextInt();
        }

        System.out.print("Enter size of second array: ");
        n = sc.nextInt();

        int b[] = new int[n];

        System.out.println("Enter second sorted array:");
        for (int i = 0; i < n; i++) {
            b[i] = sc.nextInt();
        }

        int c[] = new int[m + n];

        for (int i = 0; i < m; i++) {
            c[i] = a[i];
        }

        for (int i = 0; i < n; i++) {
            c[m + i] = b[i];
        }

        Arrays.sort(c);

        for (int i = 0; i < m; i++) {
            a[i] = c[i];
        }

        for (int i = 0; i < n; i++) {
            b[i] = c[m + i];
        }

        System.out.println("First array: " + Arrays.toString(a));
        System.out.println("Second array: " + Arrays.toString(b));
    }
}
