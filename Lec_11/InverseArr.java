import java.util.Scanner;

public class InverseArr {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        int [] arr = new int[n];
        int [] inverse = new int[n];
         
        for(int i = 0; i < n; i++){
            arr[i]  = sc.nextInt();
        }
        for(int i = 0; i < n; i++){
            inverse[arr[i] - 1] = i;
        }

        for(int i = 0; i < n; i++){
            System.out.print(inverse[i] + " ");
        }

    }
    
}
