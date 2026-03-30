package Collection03;

import java.util.HashMap;

public class TestHashMap {

	public static void main(String[] args) {
		HashMap<String, Object>	map	=	new HashMap<>(); // java 8부터 뒤쪽 generic<> 안에 생략해도 됨 

		map.put("num", 1);
		map.put("name", "송중기");
		map.put("kor", 90);
		map.put("eng", 95);
		map.put("mat", 92);
		map.put("height", 178.3);
		
		System.out.println(map); // print 할때 순서는 지 멋대로
		
		int		num		=	(int) map.get("num");
		System.out.println(num);
		// String	name	=	(String) map.get("name"); // 비추천, 작동 안할 때가 많음
		String	name	=	String.valueOf(map.get("name")); // 추천 Object -> String type 변경할때
		System.out.println(name);
		int		kor		=	(int)map.get("kor");
		System.out.println(kor);
		int		eng		=	(int)map.get("eng");
		System.out.println(eng);
		int		mat		=	(int)map.get("mat");
		System.out.println(mat);
		double	height	=	(double)map.get("height");
		System.out.println(height);
		
	} // main end

} // class TestHashMap end
