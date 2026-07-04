import java.util.Scanner;

class RotateArr{
    public static void rotate(int [] nums, int k) {
        int n = nums.length; 
        k = k%n;
        reverse(nums,0,n-1);
        reverse(nums,0,k-1);
        reverse(nums,k,n-1);
    }

    static void reverse(int[] arr, int s,int e){
        while(s<e){
            int t = arr[s];
            arr[s] = arr[e];
            arr[e] = t;
            s++;
            e--;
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
        rotate(arr, k);

        for(int i = 0; i < n; i++){
            System.out.print(arr[i]+" ");
        }
    }
}