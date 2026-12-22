package CollectionsDSA;
import java.lang.*;
import java.util.ArrayList;
public class ArrayList1{
	public static void main(String[] args) {
		ArrayList al=new ArrayList();
		al.add(34);
		al.add("kreethi");
		al.add("suresh");
		al.add(null);
		al.add(304.74);
		al.add("kreethi");
		System.out.println(al);
		System.out.println(al.contains("kreethi suresh"));
		System.out.println(al.get(2));
		System.out.println(al.isEmpty());
		System.out.println(al.size());
		System.out.println(al.remove(2));
		System.out.println(al.size());
		System.out.println(al.set(2, "ramesh"));
		
	ArrayList al2=new ArrayList();
	al2.add("kreethi");
	al2.add(783);
	al2.add(34);
	al2.add("suresh");
	al2.add("war");
	al2.add(null);
	al2.add(al2);
	System.out.println(al2);
	al.addAll(al2);
	System.out.println(al);
	al.removeAll(al2);
	System.out.println(al);
	al.retainAll(al2);
	System.out.println(al);
	
	ArrayList al3=new ArrayList();
	for(int i=0;i<=10;i++) {
		al2.add(i);
	}
	for(int i=0;i<al3.size();i++) {
		System.out.println(al3.get(i)+" ");
	}
	for(Object num:al3) {
		Integer i=(Integer)num;
		if(i%2!=0) {
			System.out.println(i);
		}  
	}
	
		
			
		}
      
	}


