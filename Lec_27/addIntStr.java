public class addIntStr {
    public static void main(String[] args){
        String s1 = new String("Hello");
        int s2 = 10;
        int s3 = 20;
        String s4 = new String("Coding");

        //String s5 = s1+s2+s3+s4;
        //String s5 = s1+(s2+s3)+s4;
        String s5 = s2+s3+s1+s4;
        System.out.println(s5);
    }
    
}
