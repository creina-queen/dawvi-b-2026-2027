package matrius;

import java.util.Scanner;

public class PolloLegion {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner sc = new Scanner(System.in);

		int casos = sc.nextInt();
		
		for(int k = 0; k < casos; k++) {
			
			int F = sc.nextInt();
			int C = sc.nextInt();

			int[][] matriu = omplirMatriu(sc, F, C);
			int res = 0;
			
			for(int i = 0; i < matriu.length; i++) {
				for(int j = 0; j < matriu[0].length; j++) {
					if(matriu[i][j]==2) {
						res = sumaVoltant(matriu, i, j);
					}
				}
			}
			if(res > 3) {
				System.out.println("SI");
			} else {
				System.out.println("NO");
			}
		}
	}

	public static int[][] omplirMatriu(Scanner sc, int files, int columnes) {
		int[][] mat = new int[files][columnes];
		for(int i=0; i<files; i++) {
			for(int j=0; j<columnes; j++) {
				mat[i][j]=sc.nextInt();
			}
		}
		return mat;
	}
	private static boolean esticDins(int[][] m, int f, int c) {
		//També podem fer:
        // return f>=0 && c>=0 && f<m.length && c<m[0].length;
		if(f<0 || c<0 || f>=m.length || c>=m[0].length) {
			return false;
		} else {
			return true;
		}
	}
	private static int sumaVoltant(int[][] m, int f, int c) {
		int acum = 0;
		for(int i=f-2; i<=f+2; i++) {
			for(int j=c-2; j<=c+2; j++) {
				if(esticDins(m,i,j)) acum += m[i][j];
			}
		}
		acum -= m[f][c];
		return acum;
	}
}
