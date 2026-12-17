package solucioExProvaMatriusDicc;

import java.util.Scanner;

public class Doraemon {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int f = sc.nextInt();
		int c = sc.nextInt();
		int[][] mat = omplirMatriu(sc,f,c);
		int fil = sc.nextInt();
		int col = sc.nextInt();
		int amunt = comptadorAmunt(mat,fil,col);
		int avall = comptadorAvall(mat,fil,col);
		int dreta = comptadorDreta(mat,fil,col);
		int esquerra = comptadorEsquerra(mat,fil,col);
		if(amunt>avall && amunt>dreta && amunt>esquerra) {
			if(amunt>mat[fil][col]) System.out.println("AMUNT");
			else System.out.println("NO SORTIR");
		}
		if(avall>amunt && avall>dreta && avall>esquerra) {
			if(avall>mat[fil][col]) System.out.println("AVALL");
			else System.out.println("NO SORTIR");
		}
		if(dreta>avall && dreta>amunt && dreta>esquerra) {
			
			if(dreta>mat[fil][col]) System.out.println("DRETA");
			else System.out.println("NO SORTIR");
		}
		if(esquerra>avall && esquerra>amunt && esquerra>dreta) {
			if(esquerra>mat[fil][col]) System.out.println("ESQUERRA");
			else System.out.println("NO SORTIR");
		}
		

	}

	private static int comptadorEsquerra(int[][] mat, int fil, int col) {
		int acum = 0;
		for(int i=0; i<col; i++) {
			acum+=mat[fil][i];
		}
		return acum;
	}

	private static int comptadorDreta(int[][] mat, int fil, int col) {
		int acum = 0;
		if(esticDins(mat,fil,col+1)) {
			for(int i=col+1; i<mat[0].length; i++) {
				acum+=mat[fil][i];
			}
		}
		return acum;
	}

	private static int comptadorAvall(int[][] mat, int fil, int col) {
		int acum = 0;
		if(esticDins(mat,fil+1,col)) {
			for(int i=fil+1; i<mat[0].length; i++) {
				acum+=mat[i][col];
			}
		}
		
		return acum;
	}

	private static boolean esticDins(int[][] mat, int f, int c) {
		// TODO Auto-generated method stub
		return f>=0&&f<mat.length&&c>=0&&c<mat[0].length;
	}

	private static int comptadorAmunt(int[][] mat, int fil, int col) {
		int acum = 0;
		for(int i=0; i<fil; i++) {
			acum+=mat[i][col];
		}
		return acum;
	}

	private static int[][] omplirMatriu(Scanner sc, int f, int c) {
		int[][] mat = new int[f][c];
		for(int i=0; i<f; i++) {
			for(int j=0; j<c; j++) {
				mat[i][j]=sc.nextInt();
			}
		}
		return mat;
	}

}
