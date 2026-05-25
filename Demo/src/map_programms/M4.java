package map_programms;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map.Entry;
import java.util.Set;

public class M4 {

	public static void main(String[] args) {
		LinkedHashMap<String,Integer> lh = new LinkedHashMap();
	    lh.put("Dhoni", 7);
	    lh.put("Virat", 18);
	    lh.put("Rohit", 45);
	    lh.put("Kl Rahul", 1);
	    System.out.println(lh);
	    System.out.println("-----------------");
	    
	    Set<Entry<String,Integer>> x = lh.entrySet();
	    for(Entry<String, Integer> lv:x) {                       //getKey(),getValue(),setValue() are the methods of entry interface.
	    	System.out.println(lv.getKey()+"="+lv.getValue());
	    }
		System.out.println("------------------");
	    	
	    	Iterator<Entry<String, Integer>> itr= x.iterator();
	    	    while (itr.hasNext()) {
				 Entry<String, Integer> s= itr.next();
				 System.out.println(s.getKey()+"="+s.getValue());
				}
			}
	    }
	

