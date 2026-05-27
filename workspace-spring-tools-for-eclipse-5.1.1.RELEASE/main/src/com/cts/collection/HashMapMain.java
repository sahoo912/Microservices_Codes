package com.cts.collection;

import java.util.HashMap;
import java.util.Map;

public class HashMapMain {

	public static void main(String[] args) {
		Map<Integer,String> map = new HashMap<Integer,String>();
		//doesn't allow duplicate key
		map.put(1, "aa");
		map.put(2, "cc");
		map.put(3, "bb");
		map.put(null, null);
		map.put(null, "ee");
		map.put(4, null);
		System.out.println(map);
		
		for(Map.Entry<Integer,String> entry : map.entrySet()) {
			System.out.println(entry.getKey()+": "+entry.getValue());
		}
		
		
		for(String i : map.values()) {
			System.out.println(i);
		}
	}

}
