package diccionaris;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Surtido1 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int casos = sc.nextInt();
		for(int i=0; i<casos; i++) {
			HashMap<String,Integer> dic = new HashMap<>();
			int galetes = sc.nextInt();
			sc.nextLine();
			for(int j=0; j<galetes; j++) {
				String nom = sc.nextLine();
				dic.put(nom, dic.getOrDefault(nom, 0)+1);
			}
			System.out.println(getMin(dic));
		}

	}

	private static int getMin(HashMap<String, Integer> dic) {
		int min = Integer.MAX_VALUE;
		for(Map.Entry<String, Integer> g : dic.entrySet()) {
			if(g.getValue()<min) min = g.getValue();
		}
		return min;
	}

}
