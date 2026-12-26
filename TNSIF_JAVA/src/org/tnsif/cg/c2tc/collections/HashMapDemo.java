package org.tnsif.cg.c2tc.collections;

import java.util.HashMap;
import java.util.Map;

public class HashMapDemo {

	public static void main(String[] args) {
		
		Map<Integer,Integer> map=new HashMap<>();
		map.put(1,122);
		map.put(2,133);
		map.put(3, 899);
		
		System.out.println(map);
		
		
		System.out.println("Map After the updation :" +map.put(2,222));
		System.out.println(map);
		
		System.out.println(map.remove(2));
		System.out.println(map);
		
		System.out.println(map.containsKey(3));
		
		Map<Integer,Integer> map1=new HashMap<>();
		map1.put(1,13);
		map1.put(2,45);
		map1.put(3, 56);
		System.out.println(map1);
		
		map1.putAll(map);
		System.out.println("Copies the values :" +map);
		
		
		
		
		
		
		// TODO Auto-generated method stub

	}

}
