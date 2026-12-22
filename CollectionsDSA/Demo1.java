package CollectionsDSA;

import java.util.Vector;

public class Demo1 {
	public static void main(String[]args) {
		Vector  al=new Vector();
		System.out.println("initial size:"+al.size());
		System.out.println("initial capacity:"+al.capacity());
		al.add(23);
		al.add(new Integer(89));
		al.add(null);
		al.add("pooja");
		al.add("pooja");
		al.add("pooja");
		al.add("pooja");
		al.add('h');
		al.add(true);
		al.add(890.83);//10th value
		al.add(53);
		System.out.println("final size:"+al.size());
		System.out.println("final capacity:"+al.capacity());
		
		System.out.println(al);
		
		
	}

}
