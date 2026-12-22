package DSA;
import java.util.Scanner;
public class Dsaclass {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int product_id=sc.nextInt();
		String product_name=sc.next();
		Float product_quatity=sc.nextFloat();		
		int product_discount=sc.nextInt();
		Boolean product_availabe=sc.nextBoolean();
		int product_price=sc.nextInt();
		String product_code=sc.nextLine();
		sc.next();
		char product_companycode=sc.next().charAt(0);
		sc.next();
		String product_desription=sc.nextLine();
	
		System.out.print(product_id);
		System.out.print(product_name);
		System.out.print(product_quatity);
		System.out.print(product_discount);
		System.out.print(product_availabe);
		System.out.print(product_price);
		System.out.print(product_code);
		System.out.print(product_companycode);
		System.out.print(product_desription);
		

	
	}
 
}
