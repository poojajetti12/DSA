package ExceptionhandlingDSA;

public class SingletryMutilcatch {

	public static void main(String[] args) {
		try {
		int arr[]=new int[5];
		arr[5]=90/0;
		String s=null;
		System.out.println(s.length());
		int val=Integer.parseInt(s);
		int index=s.charAt(14);
		Object obj="hello";
		Integer data=(Integer)obj;
		System.out.println("no errors:"+val+""+index+""+data+""+s);
	}
		catch(ArrayIndexOutOfBoundsException e) {
			System.out.println("array is out of bound");
			
		}
		catch(NumberFormatException e) {
			System.out.println("cont convert string to number");
		}
		catch(NullPointerException e) {
			System.out.println("cant find length of to null");
		}
		catch(ClassCastException e) {
			System.out.println("cannot typcast of the object");
		}
		catch(ArithmeticException e) {
			System.out.println("dont enter denomiator as zero");
		}
		catch(StringIndexOutOfBoundsException e) {
			System.out.println("string is not a out bound exception");
		}
		catch(Exception e) {
			System.out.println("main exception");
			System.out.println(e.getStackTrace());
		}

	}

}
