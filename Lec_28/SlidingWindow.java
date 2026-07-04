import java.util.*;
public class SlidingWindow {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n  = sc.nextInt();
        //int k = sc.nextInt();
        int [] arr = new int[n];
        for(int i = 0; i < n; i++){
            arr[i] = sc.nextInt();
        }
        int i = 0;
        int j = 0;
        int k = 3;
        int ans = 0;
        int sum = 0;      
        while( j < n){
            if(j-i+1 <= k){
                sum = sum + arr[j];
                j++;
            }else{
                ans = Math.max(ans,sum);
                sum = sum + arr[j];
                j++;
                sum = sum - arr[i];
                i++;
                //ans = Math.max(ans,sum);
            }
            ans = Math.max(ans,sum);
        }
        System.out.println("Maximum sum of window size " + k + " is: " + ans);
        sc.close();
    }
    
}
