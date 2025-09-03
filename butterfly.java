import java.util.*;
class butterfly{
    public static void main(String args[]){
        Scanner mp = new Scanner(System.in);
        int n = mp.nextInt();
        for(int i=1; i<=n; i++){
            for(int j=1; j<=i; j++)
            System.out.print("*");
            for(int j=1; j<=2*(n-i); j++)
            System.out.print("*");
            System.out.println();
        }
        }
}