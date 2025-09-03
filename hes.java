import java.util.Scanner;
public class hes
{
	public static void main(String[] args) {
	    Scanner mp=new Scanner(System.in);
	    char choice=mp.next().charAt(0);
        switch(choice){
            case '1': System.out.println("Withdraw"); break;
            case '2': System.out.println("Deposit"); break;
            case '3': System.out.println("Balance Check"); break;
            default: System.out.println("Thank you please enter 1-3");
        }
        
	}
}