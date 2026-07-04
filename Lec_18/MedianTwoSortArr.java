
import java.util.Scanner;

public class MedianTwoSortArr{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n1 = sc.nextInt();
        int [] arr1 = new int[n1];
        for(int i = 0; i < n; i++){
            arr[i] = sc.nextInt();
        }
        int n2 = sc.nextInt();
        int[] arr2 = new int[n2];
        for(int j = 0; j < n;j++){
            arr[j] = sc.nextInt();
        }

        int i = 0;
        int j = 0;
        int k = 0;

        while(i < arr1.lentgth && j < arr2.length){ 
            if(arr1[i] < arr2[j]){
                nums[k] = arr1[i];
                i++;
                K++;
            }else{
                nums[k] = arr2[j];
                j++;
                k++;
            }
        }
        System.out.print(nums[k]+ " ");


    }
    
}
