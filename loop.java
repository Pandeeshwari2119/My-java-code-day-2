import java.util.*;
class loop{
    public static void main(String args[]){
        Scanner mp = new Scanner(System.in);
        int a = mp.nextInt();
        int count = 0;
        while(a>0){
            a=a/10;
            count++;
        }
        System.out.println(count);
    }
}