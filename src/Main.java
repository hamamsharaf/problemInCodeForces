import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();

        while (t-- > 0) {
            int n = sc.nextInt();
            int[] a = new int[n];

            for (int i = 0; i < n; i++) {
                a[i] = sc.nextInt();
            }

            long total = 0;
            for (int i = 0; i < n - 1; i++) {
                total += Math.abs(a[i] - a[i + 1]);
            }

            long maxSave = 0;
            maxSave = Math.max(maxSave, Math.abs(a[0] - a[1]));
            maxSave = Math.max(maxSave, Math.abs(a[n - 1] - a[n - 2]));

            for (int i = 1; i < n - 1; i++) {
                long save = Math.abs(a[i] - a[i - 1]) + Math.abs(a[i] - a[i + 1])
                        - Math.abs(a[i - 1] - a[i + 1]);
                maxSave = Math.max(maxSave, save);
            }

            System.out.println(total - maxSave);
        }

        sc.close();
    }
}