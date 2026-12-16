import java.util.Scanner;

public class exp3_6 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);

        int n;

        System.out.print("Enter number of elements: ");
        n = sc.nextInt();

        int a[] = new int[n];

        System.out.println("Enter elements:");
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }

        int start = -1, end = -1;

        for (int i = 0; i < n - 1; i++) {
            if (a[i] > a[i + 1]) {
                if (start == -1) {
                    start = i;
                }
                end = i + 1;
            }
        }

        if (start == -1) {
            System.out.println("True");
        } else {
            int i = start;
            int j = end;

            while (i < j) {
                int temp = a[i];
                a[i] = a[j];
                a[j] = temp;
                i++;
                j--;
            }

            boolean sorted = true;

            for (i = 0; i < n - 1; i++) {
                if (a[i] > a[i + 1]) {
                    sorted = false;
                    break;
                }
            }

            System.out.println(sorted);
        }
    }
}
