package pa;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

public class C0804_01 {

	public static void main(String[] args) {
		
		
		// 순서x, 중복x
		HashSet set = new HashSet();
		set.add(1);
		set.add(2);
		set.add(3);
		set.add(1);
		set.add(2);
		set.add(4);
		set.add(4);
		set.add(5);
		
		//set은 순서가 없어 무조건 Iterator 사용해야함.
		Iterator list = set.iterator();
		while(list.hasNext()) {
			System.out.println(list.next());
		}
		
		
//		ArrayList list = new ArrayList(); //컬렉션
//		for (int i=0;i<10;i++) {
//			list.add(1+i);
//		}
//		list.add(100);
//		list.add(1);
//		list.add(5);
//		list.add(2);
//		
//		Iterator list2 = list.iterator();
//		while(list2.hasNext()) {
//			System.out.println(list2.next());
//		}
		
		
		
		//출력
//		for(int i=0;i<list.size();i++) {
//			System.out.println(list.get(i));
//		}
		
		
		// 인터페이스 - 미완성클래스보다 더 추상이다. --> 그냥 죄다 미완성
		// 미완성클래스 - 완성된 것도 있고, 완성되지 않은 것도 있음. --> 추상클래스
//		List list2 = new List(); //인터페이스 객체선언(x)
//		List list2 = new ArrayList(); // 다형성
//		int[] list3 = new int[3];
//		list3[0] = 1;
//		list3[1] = 2;
//		list3[2] = 3;
		
		
		
	}

}
