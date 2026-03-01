//to swap alternate numnbers in an array
package arrays;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;

public class L_07 {
    public static void main(String[] args) {
      int [] a = {1,2,3,4,5,6,7};
      int MAX = a.length;
        for(int i = 0;i<a.length;i=i+2){
            if(i+1<MAX){
                int temp = a[i];
                a[i]=a[i+1];
                a[i+1]=temp;
            }
        } 
            System.out.println(Arrays.toString(a));
         
    }
    
}
