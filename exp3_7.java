import java.util.Scanner;

public class exp3_7 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);

        int n, k;

        System.out.print("Enter number of elements: ");
        n = sc.nextInt();

        int a[] = new int[n];

        System.out.println("Enter elements:");
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }

        System.out.print("Enter K: ");
        k = sc.nextInt();

        k = k % n;

        int temp[] = new int[n];

        for (int i = 0; i < n; i++) {
            temp[i] = a[(i + k) % n];
        }

        System.out.println("Rotated array:");
        for (int i = 0; i < n; i++) {
            System.out.print(temp[i] + " ");
        }
    }
}
