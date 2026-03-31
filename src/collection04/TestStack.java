package collection04;

import java.util.Stack;

public class TestStack {

	// Java는 Stack을 class로 만들어놓았다
	public static void main(String[] args) {
		Stack<String>	stack	=	new	Stack<>();
		stack.push("Apple");
		stack.push("Banana");
		stack.push("Cherry");
		
		String st1	=	stack.pop();
		String st2	=	stack.pop();
		String st3	=	stack.pop(); // 꺼내면 remove 됨
		System.out.println(st1);
		System.out.println(st2);
		System.out.println(st3);
		
		
	} // main end

} // class TestStack end
