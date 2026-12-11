package diccionaris;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Scanner;

public class IESSabadellIncident {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int casos = sc.nextInt();
		for(int i=0; i<casos; i++) {
			int registres = sc.nextInt();
			HashMap<String,String> dic = new HashMap<>();
			List<String> tramposos = new ArrayList<>();
			for(int j=0; j<registres; j++) {
				String nom = sc.next();
				String ip = sc.next();
				if(dic.containsKey(nom)&&!ip.equals(dic.get(nom))) tramposos.add(nom);
				else dic.put(nom, ip);
			}
			
			Collections.sort(tramposos);
			System.out.println("CAS "+(i+1)+":");
			if(tramposos.size()>0) for(String t:tramposos) System.out.println(t);
			else System.out.println("TOTS NETS");
		}

	}

}
