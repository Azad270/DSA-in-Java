import java.util.Scanner;
public class ReverseNo {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int ans = 0;
        while(n > 0){
            int r = n % 10;
            n = n/10;
            ans = ans * 10 + r;
        }
        System.out.println("The reverse number is " + ans);
        
    }
    
}
