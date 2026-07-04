import java.util.Scanner;

public class BSTwoArr {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int m = sc.nextInt();
        int n = sc.nextInt();
        int [][] arr = new int[m][n];
        for(int i = 0; i < m; i ++){
            for(int j = 0; j < n; j++){
                arr[i][j] = sc.nextInt();
            }
      
        }
        int target = sc.nextInt();

        int i = 0, j = n - 1;
        while(i < m && j >= 0){
            if(arr[i][j] == target){
                System.out.print("Found at index: "+i +" "+j);
                break;
            
            }else if(arr[i][j] < target){
                i++;
            }else{        
                j--;
            }
        }
    }
    
}
