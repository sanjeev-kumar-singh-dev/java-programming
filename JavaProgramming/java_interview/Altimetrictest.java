package java_interview;

import java.util.HashMap;
import java.util.Map;

class Employeess {
	String id;

	Employeess(String id) {// initialize}
	};

	public static void main(String[] args) {
		Map<Employeess, String> map = new HashMap<>();
		map.put(new Employeess(10), "aa");//The constructor Employeess(int) is undefined
		map.put(new Employeess(10), "bb");//The constructor Employeess(int) is undefined
		map.size();
	}

}
