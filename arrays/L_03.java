//program to find the max from the given array...
package arrays;
public class L_03 {
    public static void main(String[] args) {
        int a [] = {23,45,67,89,100};
        int max=0;
        for(int i=0;i<a.length;i++){
            if(a[i]>max){
                max = a[i];
            }
        }
        System.out.println(max);
        System.out.println("hence the max value has been found in the given array");

    }
}
