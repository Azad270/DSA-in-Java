import java.util.Scanner;

class PrimeNo_eg1{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        System.out.println("The Prime Numbers from 1 to " + n + " are:");
        for(int i = 1; i <= n; i++){
            int prime = 1;
            for(int j = 2; j < i; j++){
                if(i%j == 0){
                prime = 0;
                break;
                }
            }
            if(prime == 1){
                System.out.println(i);
            }
        }
        
    }
}