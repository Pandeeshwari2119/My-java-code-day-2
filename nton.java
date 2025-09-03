import java.util.Scanner;
public class nton
{
	public static void main(String[] args) {
	    Scanner mp = new Scanner(System.in);
        int n = mp.nextInt();
        for( int i=1;i<=n;i++){
        for( int j=1;j<=n;j++)
        System.out.print("*");
        System.out.println();
        }
    }
}