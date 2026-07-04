
import java.util.Scanner;
class TrappingRainwater {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n  = sc.nextInt();
        int [] arr = new int[n];
        for(int i = 0; i < n; i++){
            arr[i] = sc.nextInt();
        }
        int result = trap(arr);
        System.out.print(result);
    }
    public static int trap(int [] height){
        if(height.length == 0) return 0;
        int n = height.length;

        int [] leftmax = new int[n];
        int [] rightmax = new int[n];

        leftmax[0] = height[0];
        for(int i = 1; i < n; i++){
            leftmax[i] = Math.max(leftmax[i - 1], height[i]);
        }
        rightmax[n-1] = height[n-1];
        for(int i = n-2; i >= 0; i--){
            rightmax[i] = Math.max(rightmax[i + 1], height[i]);
        }
        int trappedwater = 0;
        for(int i = 0; i < n; i++){
            trappedwater += Math.min(leftmax[i], rightmax[i]) - height[i];
        }
        return trappedwater;

    }
    
}
