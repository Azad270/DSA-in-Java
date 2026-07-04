import java.util.Arrays;
import java.util.Scanner;

public class Test2Q3 {
    public static void check(int nums[]) {
        int i = 0;
        int j = 1;
        int n = nums.length;
        Arrays.sort(nums);

        while(j < n) {
            if(nums[i] != nums[j]) {
                int indx = j - i;

                if(indx > n/3) {
                    System.out.print(nums[i] + " ");
                    i = j;
                    j = i+1;
                }
            } else {
                j++;
            }
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int [] arr = new int[n];
        for(int i = 0; i < n; i++){
            arr[i] = sc.nextInt();
        }
        check(arr);
        
    }
    
}
