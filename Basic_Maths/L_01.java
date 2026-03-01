package Basic_Maths;

public class L_01 {
    public static void main(String[] args) {
        int a = 1234;
        int reverse = 0;
        while(a>0){
            int lastdigit = a%10;
            reverse= (reverse*10)+lastdigit;
            a=a/10;

        }
        System.out.println(reverse);
    }
}
