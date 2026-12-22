package Sets;

import java.util.HashSet;
public class Convert {
			public static void main(String[] args) {
				HashSet<Integer> hs=new HashSet();
				//LinkedHashSet<Integer> hs=new LinkedHashSet();
				hs.add(-3);
				for(int i=0;i<=10;i++) {
					hs.add(i);
				}
				hs.add(6);
				hs.add(-2);
				hs.add(-7);
				hs.add(5);
				hs.add(0);
				System.out.println(hs);
				System.out.println("size:"+hs.size());
				System.out.println(hs.remove(6));
				System.out.println("after remove size:"+hs.size());
			}
		}
