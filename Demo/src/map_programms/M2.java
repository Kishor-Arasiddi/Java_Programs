package map_programms;
                                                      //In this program mentioned all map interface methods except 2 or 3.
import java.util.Hashtable;

public class M2 {

	public static void main(String[] args) {
		Hashtable h = new Hashtable();
		h.put("Sam", 45);
		h.put("Thamanna", 67);
		h.put(true, '$');
		h.put(50, "disha");
		h.put("Sam", 80);
		h.put(false, true);
		System.out.println(h);
	   System.out.println(h.containsKey("Thamanna"));
	   System.out.println(h.containsValue('$'));
	   System.out.println(h.size());
		System.out.println(h.isEmpty());
		System.out.println(h.get(true));

	}
	
}
