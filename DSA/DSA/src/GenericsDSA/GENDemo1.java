package GenericsDSA;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.ListIterator;
public class GENDemo1 {
	public static void main(String[]args) {
		ArrayList al=new ArrayList();
		al.add("kreethi");
		al.add("suresh");
		al.add("bahubali");
		al.add("devasena");
		al.add("ballala");
		al.add("katappa");
		al.add("rajamatha");
		System.out.println(al);
//		for(Object o:al) {
//			System.out.println(o);
//			
//		}
		Iterator<String> itr=al.iterator();
		while(itr.hasNext()) {
			System.out.println(itr.next());
			if(itr.next().contains("ballala")) {
				itr.remove();
			}
		}
		for(String str:al) {
			System.out.println(str);
		}
	}
	
	
	
	
	//lit iterator
	ListIterator<String> ltr=al.listIterator();
	while(ltr.hasNext()) {
		if(ltr.next().contains("katappa")) {
			ltr.set("shivgami");
		}
	}
	for(String str:al) {
		System.out.println(str);
	}

}
