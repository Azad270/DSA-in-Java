import java.util.Scanner;
import java.util.jar.*;
public class LSTwoArr {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int m = sc.nextInt();
        int n = sc.nextInt();
        int [][] arr = new int[m][n];
        int target = sc.nextInt();
        for(int i = 0; i < m; i ++){
            for(int j = 0; j < n; j++){
                arr[i][j] = sc.nextInt();
            }
        }
        
        for(int i = 0; i < m; i++){
            for(int j = 0; j < n; j++){
                if(arr[i][j] == target){
                    System.out.print("Found at index: "+i+" "+j);
                    return;
                }
            }
        }
    }
    
}
