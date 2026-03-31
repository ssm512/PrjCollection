package Collection02;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

public class TestHashSet {

	public static void main(String[] args) {
		
		//HashSet<String> set		=	new HashSet<>();
		Set<String> set		=	new HashSet<>();
		set.add("Java");
		set.add("Html");
		set.add("Oracle");
		set.add("Spring");
		set.add("Java"); // add 안에 중복성검사를 하는 기능이 들어가 있음
		System.out.println(set.size()); // 4
		System.out.println(set);
		
		// Iterator를 써서 하나씩 출력, 일종의 지정하는 손가락이라고 생각하셈
		for (Iterator iterator = set.iterator(); iterator.hasNext();) {
			String name = (String) iterator.next();
			System.out.print(name + " ");
		}
		System.out.println("----------");
		
		for (String string : set) {
			System.out.println(string);
		}
		
	} // main end

} // class TestHashSet end
