import java.util.Scanner;
public class hen
{
	public static void main(String[] args) {
	    Scanner mp = new Scanner(System.in);
        int n = mp.nextInt();
        for( int row=1;row<=n;row++){
        for( int col=1;col<=n-row;col++)
        System.out.print(" ");
         for( int col=1;col<=row;col++)
        System.out.print("*");
        System.out.println();
        }
    }
}