import java.util.*;

public class swVar {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n  = sc.nextInt();
        int [] arr = new int[n];
        for(int i = 0; i < n; i++){
            arr[i] = sc.nextInt();
        }
        int i = 0;
        int j = 0;
        int ans = 0;
        int sum = 0;
        int givenSum = 5;
        while(j<n){
            sum = sum + arr[j];
            if(sum < givenSum){
                j++;
            }
            else{
                while(sum > givenSum){
                    sum = sum - arr[i];
                    i++;
                }
                ans = Math.max(ans,j-i+1);
                j++;
            }
        }
        System.out.println(ans);
        sc.close();
    }
}
