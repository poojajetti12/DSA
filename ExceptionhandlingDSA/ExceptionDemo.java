package ExceptionhandlingDSA;
import java. util.Scanner;
public class ExceptionDemo {
	public static void main(String[]args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the number:");
		int fnum1=sc.nextInt();
		System.out.println("enter the second number:");
		int fnum2=sc.nextInt();
try {
	int result=fnum1/fnum2;
	System.out.println("result is:"+result);
    }
    catch(ArithmeticException e) {
	System.out.println("please enter denominator as zero..");
}
finally {
	System.out.println("always executed to close connected");
}
System.out.println("remaining 1000 lines of code...");
			
		}
	}
