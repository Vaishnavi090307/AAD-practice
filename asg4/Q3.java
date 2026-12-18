package asg4;

public class Q3 {
    public static void main(String[] args) {
        int[] a = {1, 2, 3, 2, 4, 2, 5, 3};
        int maxCount = 0;
        int element = 0;
        for (int i = 0; i < a.length; i++) {
            int count = 0;
            for (int j = 0; j < a.length; j++) {
                if (a[i] == a[j]) {
                    count++;
                }
            }
            if (count > maxCount) {
                maxCount = count;
                element = a[i];
            }
        }
        System.out.println("Most frequent element = " + element);
        System.out.println("Frequency = " + maxCount);
    }
}
