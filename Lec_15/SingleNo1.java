import java.util.Scanner;

public class SingleNo1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int result = 0;

        for (int i = 0; i < 32; i++) {
            int sum = 0;
            for (int j = 0; j < n; j++) {
                if (((arr[j] >> i) & 1) == 1) {
                    sum++;
                }
            }
            if (sum % 3 != 0) {
                result = result | (1 << i);
            }
        }

        System.out.println(result);
    }
}