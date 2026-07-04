

import java.util.Scanner;
public class ProductArr{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int arr[] = new int[n];

        for(int i = 0; i < n; i++){
            arr[i] = sc.nextInt();
        }
        dis(arr,n);
    }
    
    public static void dis(int [] arr, int n){
        int product = 1;
        for(int i = 0; i < n; i++){
          product = product * arr[i];
          
        }

        for(int i = 0; i < n; i++){
            arr[i] = product/arr[i];
        }
        for(int i = 0; i < n; i++){
            System.out.print(arr[i] + " ");
        }
    }
}
