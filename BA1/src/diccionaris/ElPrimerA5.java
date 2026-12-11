package diccionaris;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class ElPrimerA5 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		HashMap<String,Integer> jugadores = new HashMap<>();
		String nombre = "";
		boolean ganador = false;
		String jugador = sc.nextLine();
		while(!ganador && !jugador.equals("xxx")) {
			jugadores.put(jugador, jugadores.getOrDefault(jugador, 0)+1);
			
			int max = Integer.MIN_VALUE;
			
			for(Map.Entry<String, Integer>c : jugadores.entrySet()) {
				if(c.getValue()>max) {
					max = c.getValue();
					nombre = c.getKey();
					if(max == 5) {
						ganador = true;
					}else {
						nombre = "NO";
					}
				}
			}
			jugador = sc.nextLine();
		}
		System.out.println(nombre);
	}

}
