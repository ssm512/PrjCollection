package collection04;

import java.util.LinkedList;
import java.util.Queue;

public class TestQueue {

	// Queue는 Java에 class가 없다 -> LinkedList를 사용하여 Queue를 흉내낸다
	public static void main(String[] args) {
		// Java에서 Queue는 interface 이다
		Queue<String>	queue	=	new	LinkedList<>();
		queue.add("일");
		queue.add("월");
		queue.add("화");
		queue.add("수");
		queue.add("목");
		queue.add("금");
		queue.add("토");
		
		// poll() 꺼내는
		System.out.println(queue.size());
		System.out.println(queue.poll() + queue.size());
		System.out.println(queue.poll() + queue.size());
		System.out.println(queue.poll() + queue.size());
		System.out.println(queue.poll() + queue.size());
		System.out.println(queue.poll() + queue.size());
		System.out.println(queue.poll() + queue.size());
		System.out.println(queue.poll() + queue.size());
	} // main end

} // class TestQueue end
