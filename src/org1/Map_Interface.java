package org1;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Map.Entry;

public class Map_Interface {
	public static void main(String[] args) {
		
		// Map hm = new HashMap();
		//  HashMap hm = new HashMap();
		HashMap<Integer, String> hm = new HashMap<Integer, String>();
		 
		 // adding
		hm.put(121, "Sam");
		hm.put(122, "Sami");
		hm.put(123, "Sameer");
		hm.put(124, "ABC");
		hm.put(124, "Sameera");
		
		System.out.println("Printing the Map: "+hm);
		
		// remove
		hm.remove(124);
		System.out.println("After removing the map is: "+hm);
		
		//access the value of key
		System.out.println(hm.get(123));
		
		// get all the keys from hashmap
		System.out.println("Keys in this map: "+hm.keySet());
		System.out.println("Values in this map: "+hm.values());
		System.out.println("K,V pair in this map: "+hm.entrySet());
		
		// reading
		// for each loop
		
		for(int k: hm.keySet()) {
			System.out.println(k+" : "+hm.get(k));
		}
		
		// iterator
		System.out.println("------------------------");
		Iterator<Entry<Integer,String>> it =  hm.entrySet().iterator();
		while(it.hasNext()) {
			//System.out.println(it.next());
			Entry<Integer, String> entry = it.next();
			System.out.println(entry.getKey()+" : "+entry.getValue());
			
		}
		
		System.out.println("-----------------------");
		Iterator it1 =  hm.entrySet().iterator();
		while(it1.hasNext()) {
			//System.out.println(it.next());
			Entry entry =(Entry) it1.next();
			System.out.println(entry.getKey()+" : "+entry.getValue());
			
		}
		//clear
		hm.clear();
		
		System.out.println("After clear, is empty: "+hm.isEmpty());
		
		
		 
	}

}
