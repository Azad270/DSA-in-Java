 import java.util.Scanner;

public class FirstBadVersion {
    public static void main(String[] args) {
        Scanner sc  = new Scanner(System.in);
        int n = sc.nextInt();
        int [] arr = new int[n];
        for(int i = 0; i < n; i++){
            arr[i] = sc.nextInt();
        }
        int s = 0;
        int e = n;
        int mid = (s + (e - s))/2; 
        while(s<e){
            if(isBadversion(mid)){
                e = mid;
            }else{
                s = mid + 1;
            }
        }

    }
    
}
