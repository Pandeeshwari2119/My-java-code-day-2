import java.util.*;
class number{
    public static void main(String args[]){
        Scanner mp = new Scanner(System.in);
        int a = mp.nextInt();
        int dig = 0;
        
        while(a>=0){
            dig = a%10;
            a=a/10;
            dig++;
        }
        System.out.println(dig);
    }
}