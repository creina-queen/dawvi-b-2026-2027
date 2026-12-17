package solucioExProvaMatriusDicc;

import java.util.Scanner;

public class SopaUwUs {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int f = sc.nextInt();
		int c = sc.nextInt();
		String[][] mat = omplirMatriu(sc,f,c);
		int fil = sc.nextInt();
		int col = sc.nextInt();
		
		String fila = obtenirFila(mat,fil);
		String columna = obtenirColumna(mat,col);
		
		if(fila.contains("uwu")&&columna.contains("uwu")) {
			System.out.println("UWU");
		} else if (fila.contains("uwu")||columna.contains("uwu")) {
			System.out.println("uwu");
		} else {
			System.out.println("uwun’t");
		}

	}

	private static String obtenirColumna(String[][] mat, int col) {
		String columna = "";
		for(int i=0; i<mat.length; i++) {
			columna+=mat[i][col];
		}
		return columna;
	}

	private static String obtenirFila(String[][] mat, int fil) {
		String fila = "";
		for(int i=0; i<mat[0].length; i++) {
			fila+=mat[fil][i];
		}
		return fila;
	}

	private static String[][] omplirMatriu(Scanner sc, int f, int c) {
		String[][] mat = new String[f][c];
		for(int i=0; i<f; i++) {
			for(int j=0; j<c; j++) {
				mat[i][j]=sc.next();
			}
		}
		return mat;
	}

}
