package Collection01;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class TestArrayList {

	public static void main(String[] args) {
		// 배열 만들고 출력
		int	[]	arr		=	new	int[3];
		arr[0]			=	10;
		arr[1]			=	20;
		arr[2]			=	30;
		//arr[3]			=	40; //  ArrayIndexOutOfBoundsException // 0~2  
		
		for (int i = 0; i < arr.length; i++) {
			System.out.print(arr[i] + " ");
		} // for문 end
		System.out.println();
		
		// ------------------------------------------------------------
		// ArrayList import 해야됨
		// 추가는 변수.add(값);
		//ArrayList<Integer> numList	=	new ArrayList<>();
		List<Integer> numList	=	new ArrayList<>();
		numList.add(10);
		numList.add(20);
		numList.add(30);
		numList.add(40);
		numList.add(50);
		
		for (int i = 0; i < numList.size(); i++) {
			System.out.print(numList.get(i) + " ");
		}
		System.out.println();
		
		numList.add(100);
		numList.add(77);
		for (Integer num : numList) { // 들어간 순서대로 출력됨, 입력한 순서대로 저장되어 있음
			System.out.print(num + " ");
		}
		System.out.println();
		// 오름차순
		Collections.sort(numList, (a, b) -> a-b );
		System.out.println(numList);
		// 내림차순
		Collections.sort(numList, (a, b) -> b-a );
		System.out.println(numList);
	} // main end

} // class TestArrayList end
