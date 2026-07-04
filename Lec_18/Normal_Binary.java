import java.util.Scanner;

public class Normal_Binary{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int [] arr = new int[n];
        for(int i = 0; i < n; i++){
            arr[i] = sc.nextInt();
        }
        
        int target = 5;
        int s = 0;
        int e = n - 1;
        while (s <= e) {
            int mid = (s + e) / 2;

            if (arr[mid] == target) {
                System.out.println(mid);
                return;   // 🔥 exit immediately
            } 
            else if (arr[mid] < target) {
                s = mid + 1;
            } 
            else {
                e = mid - 1;
            }
        }

        System.out.println(-1);
    }
}