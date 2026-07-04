public class reversewords {
    public static void main(String[] args) {
        String s = new String("the sky is blue");
        String[] arr = s.split(" +");
        String ans="";
        /*for(int i = arr.length-1; i >= 0;i--){
            ans += arr[i]+" ";
        }
        System.out.println(ans.trim());*/
        for(int i = arr.length-1; i >= 0;i--){
            if(i != 0){
                ans += arr[i]+" ";
            }else{
                ans += arr[i];
            }
        }
        System.out.println(ans);
    }
}
    

