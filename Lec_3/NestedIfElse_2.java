import java.util.Scanner;
public class NestedIfElse_2{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        if(n >= 300 && n <= 460){
            System.out.println("You won a MacBook!");
            if(n >= 300 && n <= 380){
                System.out.println("Model: M1 Mac");
            }else if(n >= 381 && n <= 460){
                System.out.println("Model: M2 Mac");
            }
        }else if(n >= 200 && n <= 280){
            System.out.println("You Won a pack of Kurkure!");
            if(n >= 200 && n <= 240){
                System.out.println("Flavour: Chilli Kurkure");
            }else if(n >= 241 && n <= 280){
                System.out.println("Flavour: Onion Kurkure");
            }
        }else if(n >= 1100 && n <= 1500){
            System.out.println("You Won a Cycle!");
            if(n >= 1100 && n <= 1300){
                System.out.println("Brand: Avon Cycle");
            }else if(n >= 1300 && n <= 1500){
                System.out.println("Brand: Hero Cycle");
            }
        }else if(n >= 50 && n <= 80){
            System.out.println("You Won a bike!");
            if(n >= 50 && n <= 65){
                System.out.println("Model: Bullet");
            }else if(n >= 65 && n <= 80){
                System.out.println("Model: Rajdoot");
            }
        }else{
            System.out.println("Better luck next time.");
        }
        
    }
    
}
