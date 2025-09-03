import java.util.*;
class display{
    public static void main(String args[]){
        Scanner mp = new Scanner(System.in);
        int a = mp.nextInt();
        int digit=0;
        while(a>0){
            digit=a/10;
            System.out.println(digit+" ");
            a=a/10;
        }
    }
}