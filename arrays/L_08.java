//how to print an array 
package arrays;
import java.util.Arrays; //this is key package
public class L_08 {
    public static void main(String[] args) {
        int a [] = {1,2,3,4,5,6,6};
        System.out.println(Arrays.toString(a)); //this is the standard way

        //looping way
        for(int i = 0;i<a.length;i++){
            System.out.print(a[i]+" ");
            
        }
    }
}
