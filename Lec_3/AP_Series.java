import java.util.Scanner;
public class AP_Series {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int d = sc.nextInt();
        int n = sc.nextInt();

        for(int i = 0; i <= n; i++){
            System.out.println(a);
            a += d;
        }

    }
    
}
