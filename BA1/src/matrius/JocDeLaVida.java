package matrius;

import java.util.Scanner;

public class JocDeLaVida {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int f=sc.nextInt();
		int c=sc.nextInt();
		int[][] mat = omplirMatriu(f,c,sc);
		int[][] res = new int[f][c];
		for(int i=0; i<mat.length; i++) {
			for(int j=0; j<mat[0].length; j++) {
				if(comptaVius(mat,i,j)>=2 && comptaVius(mat,i,j)<=3) res[i][j] = 1;
			}
		}
		printarMatriu(res);
		

	}

	private static int comptaVius(int[][] mat, int i, int j) {
		int cont = 0;
		if(esticDins(mat,i-1,j) && mat[i-1][j]==1) {
			cont++;
		}
		if(esticDins(mat,i-1,j-1) && mat[i-1][j-1]==1) {
			cont++;
		}
		if(esticDins(mat,i-1,j+1) && mat[i-1][j+1]==1) {
			cont++;
		}
		if(esticDins(mat,i+1,j)&&mat[i+1][j]==1) {
			cont++;
		}
		if(esticDins(mat,i+1,j+1)&&mat[i+1][j+1]==1) {
			cont++;
		}
		if(esticDins(mat,i+1,j-1)&&mat[i+1][j-1]==1) {
			cont++;
		}
		if(esticDins(mat,i,j-1)&&mat[i][j-1]==1) {
			cont++;
		}
		if(esticDins(mat,i,j+1)&&mat[i][j+1]==1) {
			cont++;
		}
		return cont;
	}


	private static void printarMatriu(int[][] mat) {
		for(int i=0; i<mat.length; i++) {
			for(int j=0; j<mat[0].length; j++) {
				System.out.print(mat[i][j]);
			}
			System.out.println();
		}
		
	}

	private static boolean esticDins(int[][] mat, int f, int c) {
		// TODO Auto-generated method stub
		return f>=0&&f<mat.length&&c>=0&&c<mat[0].length;
	}

	private static int[][] omplirMatriu(int f, int c, Scanner sc) {
		int[][] m = new int[f][c];
		for(int i=0; i<f; i++) {
			String linia = sc.next();
			for(int j=0; j<c; j++) {
				m[i][j]=Integer.parseInt(linia.charAt(j)+"");
			}
		}
		return m;
	}

}
