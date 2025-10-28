package org1;

import java.util.Iterator;
import java.util.Map.Entry;
import java.util.Properties;
import java.util.Set;

public class Property {
	public static void main(String[] args) {
		
		Properties p = System.getProperties();
		Set s = p.entrySet();
		
		Iterator it = s.iterator();
		
		while(it.hasNext()) {
			Entry e = (Entry)it.next();
			
			System.out.println(e.getKey()+" "+e.getValue());
		}
		
	}

}
