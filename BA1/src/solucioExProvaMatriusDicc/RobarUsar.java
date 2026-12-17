package solucioExProvaMatriusDicc;

import java.util.Map;
import java.util.Scanner;
import java.util.TreeMap;

public class RobarUsar {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		TreeMap<String,Integer> dic = new TreeMap<>();
		String accio = sc.next();
		while(!accio.equals("FI")) {
			String element = sc.next();
			if(accio.equals("ROBAR") && dic.getOrDefault(element, 0)<5) dic.put(element, dic.getOrDefault(element, 0)+1);
			else if (accio.equals("USAR") && dic.getOrDefault(element, 0)>0) dic.put(element, dic.getOrDefault(element, 0)-1);
			accio = sc.next();
		}
		System.out.println(dic);
		inventariPle(dic);
		inventariBuit(dic);
	}

	private static void inventariBuit(TreeMap<String, Integer> dic) {
		int buit = 0;
		for(Map.Entry<String, Integer> e : dic.entrySet()) {
			if(e.getValue()==0) buit++;
		}
		System.out.println("inventari buit: "+buit);
		
	}

	private static void inventariPle(TreeMap<String, Integer> dic) {
		int ple = 0;
		for(Map.Entry<String, Integer> e : dic.entrySet()) {
			if(e.getValue()==5) ple++;
		}
		System.out.println("inventari ple: "+ple);
		
	}

}
