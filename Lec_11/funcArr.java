
import java.util.Scanner;
public class funcArr {
    public static void display(int[] arr, int k){
        for(int i = 0; i < arr.length; i++){
            if(arr[i] == k){
                System.out.print(arr[i] + " ");
            }
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int arr[] = new int[n];

        for(int i = 0; i < n; i++){
            arr[i] = sc.nextInt();
        }
        int k = sc.nextInt();
        display(arr, k);
    }
}
