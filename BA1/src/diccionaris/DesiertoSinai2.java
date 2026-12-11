package diccionaris;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class DesiertoSinai2 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		int casos = sc.nextInt();
		
		for(int i=0; i<casos; i++) {
			int casos2 = sc.nextInt();
			sc.nextLine();
			
			HashMap <String, Integer> nikanika = new HashMap<>();
			
			
			for(int e=0; e<casos2; e++) {
				String [] frase = sc.nextLine().split(" ");
				
				int voto = Integer.parseInt(frase[frase.length-1]);
				String nom = "";
				
				for(int h=0;h<frase.length-1;h++) {
					nom+=frase[h];
				}
				
				nikanika.put(nom, nikanika.getOrDefault(nom, 0)+voto);
			}
			String nombrepro = "";
			int primero = 0;
			
			for(Map.Entry<String, Integer> n: nikanika.entrySet()) {
				if(primero<n.getValue()) {
					primero=n.getValue();
					nombrepro=n.getKey();
				}
				
			}
			
			System.out.println(nombrepro);
			nikanika.clear();
		}

	}

}
