package com.eq.collections;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Demo4HashMap {

	public static void main(String[] args) {
		
		Map<Integer, String> map1=new HashMap<Integer, String>();
		
		map1.put(101, "john");
		map1.put(102, "saul");
		map1.put(103, "kim");
		map1.put(103, "peter");
		
		
//		System.out.println(map1);
//		
//		System.out.println(map1.get(101));
		
		Map<Integer, String> map2=new HashMap<Integer, String>();
		
	    map2.put(101, "john1");
	    map2.put(102, "saul2");
	    map2.put(103, "kim3");
	    map2.put(103, "peter4");
		
		List<Map<Integer, String>> lists=new ArrayList<Map<Integer, String>>();
		
		lists.add(map1);
		lists.add(map2);
		
		System.out.println(lists.size());
		
		System.out.println(lists.get(1).get(103));
	}

}
