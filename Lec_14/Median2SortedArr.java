import java.util.Scanner;
public class Median2SortedArr {
    public double medianSort(int [] nums1, int [] nums2){
        int m = nums1.length;
        int n = nums2.length;
        int [] ans = new int[m+n];
        int i = 0;
        int j = 0;
        int k = 0;

        while(i < m && j < n){
            if(nums1[i] <= nums2[j]){
                ans[k] = nums1[i];
                i++; 
            }else{
                ans[k] = nums2[j];
                j++;
            }
            k++;
        }
        while(i < m){
            ans[k] = nums1[i];
            i++;
            k++; 
        }
        while(j < n){
            ans[k] = nums2[j];
            j++;
            k++;
        }
        if((m+n) % 2 != 0 ){
            return (double)ans[(m+n)/2];
        }else{
            int mid = (m+n)/2;
            return (double)(ans[mid] + ans[mid-1])/2;
        }
    }
     public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int m = sc.nextInt();
        int[] nums1 = new int[m];
        for (int i = 0; i < m; i++) {
            nums1[i] = sc.nextInt();
        }

        int n = sc.nextInt();
        int[] nums2 = new int[n];
        for (int i = 0; i < n; i++) {
            nums2[i] = sc.nextInt();
        }

        Median2SortedArr obj = new Median2SortedArr();
        double result = obj.medianSort(nums1, nums2);

        System.out.println(result);
    }
    
}
