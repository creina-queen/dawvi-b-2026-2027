package matrius;

import java.util.Scanner;

public class bomberman {
	public static void main(String[] args) {
		//RESOLT PER PAULA
		Scanner sc = new Scanner(System.in);

		int filas = sc.nextInt();
		int columnas = sc.nextInt();
		
		int[][]matriz = rellenarMatriz(sc, filas, columnas);
		
		int x = sc.nextInt();
		int y = sc.nextInt();
		
		int puntos = 0;
		
		for(int i = 0; i < columnas; i++) {
			puntos+=matriz[x][i];
		}
		for(int i = 0; i < filas; i++) {
			if(i!=x) {
				puntos += matriz[i][y];
			}
		}
		
		System.out.println(puntos);
	}
	
	
	public static int[][] rellenarMatriz(Scanner sc, int filas, int columnas){
		
		int[][]matriz = new int [filas][columnas];
		
		for(int i = 0; i < matriz.length; i++) {
			for(int k = 0; k < matriz[i].length; k++) {
				matriz[i][k] = sc.nextInt();
			}
		}
		return matriz;
	}
	
	public static void printarMatriu(int[][] matriz) {
		
		for(int i = 0; i < matriz.length; i++) {
			for(int k = 0; k < matriz[0].length; k++) {
				System.out.println(matriz[i][k] + " ");
			}
			System.out.println();
		}
		System.out.println();
	}

}
