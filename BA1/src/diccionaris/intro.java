package diccionaris;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Scanner;
import java.util.TreeMap;

public class intro {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		HashMap<String,Integer> cotxes = new HashMap<>();
		cotxes.put("toyota", 20);
		cotxes.put("tesla", 0);
		cotxes.putIfAbsent("seat", 12);
		System.out.println(cotxes);
		System.out.println(cotxes.get("toyota"));
		System.out.println(cotxes.getOrDefault("seat",0));
		System.out.println(cotxes.size());
		int max = Integer.MIN_VALUE;
		String marca = "";
		for(Map.Entry<String,Integer> c : cotxes.entrySet()) {
			if(c.getValue()>max) {
				max = c.getValue();
				marca= c.getKey();
			}
		}
		System.out.println(marca+": "+max);
		LinkedHashMap<String,Integer> orden = new LinkedHashMap<>();
		TreeMap<String,Integer> alfa = new TreeMap<>();
		orden.put("toyota", 20);
		orden.put("tesla", 0);
		orden.put("seat", 12);
		alfa.put("toyota", 20);
		alfa.put("tesla", 0);
		alfa.put("seat", 12);
		System.out.println(orden);
		System.out.println(alfa);
	}

}
