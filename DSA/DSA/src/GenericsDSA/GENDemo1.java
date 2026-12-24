package GenericsDSA;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.ListIterator;

public class GENDemo1 {

    public static void main(String[] args) {

        ArrayList<String> al = new ArrayList<>();

        al.add("kreethi");
        al.add("suresh");
        al.add("bahubali");
        al.add("devasena");
        al.add("ballala");
        al.add("katappa");
        al.add("rajamatha");

        System.out.println("Original List:");
        System.out.println(al);

        // Iterator
        Iterator<String> itr = al.iterator();

        while (itr.hasNext()) {

            String str = itr.next();

            if (str.contains("ballala")) {
                itr.remove();
            }
        }

        System.out.println("\nAfter removing ballala:");

        for (String str : al) {
            System.out.println(str);
        }

        // ListIterator
        ListIterator<String> ltr = al.listIterator();
        while (ltr.hasNext()) {
            if (ltr.next().contains("katappa")) {
                ltr.set("shivgami");
            }
        }
        System.out.println("\nAfter replacing katappa:");

        for (String str : al) {
            System.out.println(str);
        }
    }
}
