//finding what is the maxcount of consecutive 1's occuring in an array...
package arrays;
public class L_06 {

    
    public static void main(String[] args) {
        returning();
        
    
    }
    public static int returning(){
        int a []={1,1,0,1,1,1,0,0,1,1,1,1,1,1,1,1};
        int maxcount = 0;
        int currentcount = 0;
        for(int i = 0;i<a.length;i++){
            if(a[i]==1){
                currentcount++;
                if(currentcount>maxcount){
                    maxcount=currentcount;
                }
            else{
                currentcount=0;
            }
            }
        }
        System.out.println(maxcount);
        return maxcount;
    }
}

//DOUBT DOUBT DOUBT DOUBT