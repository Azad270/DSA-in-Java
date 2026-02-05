import java.util.Scanner;
public class NestedIfElse_1{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        if(n >= 300  && n <= 460){
            System.out.println("The prize is MacBook"); 
        }else if(n >= 200 && n <= 280){
            System.out.println("The prize is kurkure");
        }else if(n >= 1100 && n <= 1500){
            System.out.println("The prize is cycle");
        }else if(n >= 60 && n <= 100){
            System.out.println("The prize is Bike");
        } else{
            System.out.println("Better luck next time");
        }
    }
    
}
