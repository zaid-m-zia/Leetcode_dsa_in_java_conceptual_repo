//finding the sum of an array using java 
package arrays;
public class L_05 {
    public static void main(String[] args) {
        int a [] = {23,45,56,67,78};
        int sum = 0;
        for(int i = 0;i<a.length;i++){
            sum+=a[i];
            
        }
        System.out.println(sum);
    }
}
