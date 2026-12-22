package Sets;
import java.util.TreeSet;
public class TreeSetDemo {

	public static void main(String[] args) {
		TreeSet<String> ts=new TreeSet();
		ts.add("kreethi");
		ts.add("sam");
		ts.add("ram");
		ts.add("suresh");
		ts.add("shiva");
		ts.add("ganesh");
		System.out.println(ts);
		System.out.println(ts.descendingSet());

	}

}
