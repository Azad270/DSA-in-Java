
import java.util.Scanner;
public class solution{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for(int i = 0; i < n; i++){
            arr[i] = sc.nextInt();
        }
        
        int i=n-1;
        int j=n-2;

        while(j>0){
            if(arr[i]==1 && arr[j]==0){
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j]= temp;
                i--;
                j--;
            }
            else{
                j--;
            }
        }
        for(i = 0; i < n; i++){
            System.out.print(arr[i]+" ");
        }
    }
    
}
