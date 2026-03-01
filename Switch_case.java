public class Switch_case {
    public static void main(String[] args) {
        for(int i=0;i<=10;i++){
            switch(i%2){
                case 0:
                    System.out.println(i+"is divisible by 2");  break;
                default:
                     System.out.println(i+"qnot divisible by 2"); break;
            }
        }
    }
}
