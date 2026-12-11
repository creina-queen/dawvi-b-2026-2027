package matrius;

import java.util.Scanner;

public class Simetries {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int casos = sc.nextInt();
		for(int i=0; i<casos; i++) {
			int f = sc.nextInt();
			int c = sc.nextInt();
			char[][] mat = omplirMatriu(sc,f,c);
			boolean vertical = simetriaVertical(mat);
			boolean horitzontal = simetriaHoritzontal(mat);
			if(vertical&&horitzontal) {
				System.out.println("DOBLE");
			} else if(vertical) {
				System.out.println("VERTICAL");
			} else if(horitzontal) {
				System.out.println("HORITZONTAL");
			} else {
				System.out.println("CAP");
			}
		}

	}

	private static boolean simetriaHoritzontal(char[][] mat) {
		int files = mat.length/2;
		boolean simetria = true;
		for(int i=0; i<files; i++) {
			for(int j=0; j<mat[0].length; j++) {
				if(mat[i][j]!=mat[mat.length-1-i][j]) simetria = false;
			}
		}
		return simetria;
	}

	private static boolean simetriaVertical(char[][] mat) {
		int columnes = mat[0].length/2;
		boolean simetria = true;
		for(int i=0; i<mat.length; i++) {
			for(int j=0; j<columnes; j++) {
				if(mat[i][j]!=mat[i][mat[0].length-1-j]) simetria = false;
			}
		}
		return simetria;
	}

	private static char[][] omplirMatriu(Scanner sc, int f, int c) {
		char[][] mat = new char[f][c];
		for(int i=0; i<f; i++) {
			for(int j=0; j<c; j++) {
				mat[i][j] = sc.next().charAt(0);
			}
		}
		return mat;
	}

}
