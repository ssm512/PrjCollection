package Collection01;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class ListTest {

	public static void main(String[] args) {
		
		// 배열 -> ArrayList 로 변경
		String	[]	names				=	{ "홍길동", "이길동", "박길동", "최길동" };
		List<String>	nameList		=	Arrays.asList(names);
		System.out.println(nameList);
				
		// nameList.add("나길동"); //  java.lang.UnsupportedOperationException
		// Arrays.asList() 변환한 리스트는 add() 할 수 없다 <- size() 변경 불가능
		// 배열을 ArrayList처럼 보이도록만 한 것이라 생각하면 됨
		for (int i = 0; i < nameList.size(); i++) {	// data 추가 삭제는 불가능 하지만 get으로 꺼낼서 볼수는 있음
			String name	=	nameList.get(i);
			System.out.print(name + " ");
		}
		System.out.println();
		
		// sort
		// Collection.sort( nameList ); // ascending sort
		
		Collections.sort( nameList );
		System.out.println(nameList);
		
		// 오름차순 정렬된 ArrayList 뒤집기
		// ascending 후 reverse
		Collections.reverse(nameList); // 이거는 ascending 해놓은걸 reverse만 한것임
		System.out.println(nameList);
		
		// 람다식 : (a, b) -> a.compareTo(b) 은 아래의 문장3줄을 줄인거
		// boolean func(String a, String b) {
		// 		return	a.compareTo(b); // 문자열의 순서를 따짐, equals가 아니라 compareTo를 써야 sorting이 가능함
		// }
		
		// 오름차순
		Collections.sort( nameList, (a, b) -> a.compareTo(b) );
		System.out.println(nameList);
		
		// 내림차순
		Collections.sort( nameList, (a, b) -> b.compareTo(a) );
		System.out.println(nameList);
		
	} // main end

}// class ListTest end
