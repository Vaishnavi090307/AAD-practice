import java.util.Scanner;

public class exp3_1 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);

        int n, i, j, max, temp;

        System.out.print("Enter number of elements: ");
        n = sc.nextInt();

        int a[] = new int[n];

        System.out.println("Enter elements:");
        for (i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }

        for (i = 0; i < n - 1; i++) {
            max = i;

            for (j = i + 1; j < n; j++) {
                if (a[j] > a[max]) {
                    max = j;
                }
            }

            temp = a[i];
            a[i] = a[max];
            a[max] = temp;
        }

        System.out.println("Sorted array in non-increasing order:");
        for (i = 0; i < n; i++) {
            System.out.print(a[i] + " ");
        }
    }
}

