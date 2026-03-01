//running a loop on an array
package arrays;
public class L_02 {
    public static void main(String[] args) {
        int []a={23,54,76,87};
        for(int i=1;i<=a.length;i++){         //printing from 1 (showing the size of array)
            System.out.println(i);
        }

        System.out.println();

        for(int i=0;i<a.length;i++){         //printing from 0 to n-1 (showing the index of all elements of an array)
            System.out.println(i);
        }
    }
}
