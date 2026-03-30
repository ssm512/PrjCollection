package Collection02;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Objects;
import java.util.TreeSet;

class Student {
	// field
	private	int		id;
	private	String	name;
	
	// constructor
	public Student(int id, String name) {
		this.id = id;
		this.name = name;
	}
	
	//method	
	@Override
	public String toString() {
		return "Student [id=" + id + ", name=" + name + "]";
	}

	@Override
	public int hashCode() {
		return Objects.hash(id, name);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Student other = (Student) obj;
		return id == other.id && Objects.equals(name, other.name);
	}
}

public class TestSetStudent {

	public static void main(String[] args) {
		
		ArrayList<Student>	studList		=	new	ArrayList<>();
		// Student		s1	=	new	Student(1,"가나");
		studList.add(new	Student(1,"가나"));
		studList.add(new	Student(2,"나다"));
		studList.add(new	Student(3,"다나"));
		studList.add(new	Student(1,"가나"));
		
		System.out.println(studList);
		System.out.println(studList.size());
		System.out.println("------------------");
		
		//----------------------------------------------------------
		HashSet<Student>	studSet	=	new	HashSet<>();
		studSet.add(new	Student(1,"가나"));
		studSet.add(new	Student(2,"나다"));
		studSet.add(new	Student(3,"다나"));
		studSet.add(new	Student(1,"가나")); // new 들어가면 hash code는 무조건 새로 나옴, 따라서 equals를 재정의해놓아야됨
		
		System.out.println(studSet);
		System.out.println(studSet.size());

	} // main end

} // class TestSetStudent end
