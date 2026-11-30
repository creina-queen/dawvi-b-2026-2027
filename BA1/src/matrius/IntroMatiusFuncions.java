package matrius;

import java.util.Arrays;
import java.util.Scanner;

public class IntroMatiusFuncions {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		 int[] array = new int[2];
		 int[][] matriu = new int[4][3];
		 
		 System.out.println(Arrays.deepToString(matriu));
		 printarMatriu(matriu);
		 
		 int[][] nova = {{1,7,8},{7,5,6}};
		 printarMatriu(nova);
		 
//		 int[][] pepita = omplirMatriu(sc, 2, 2);
//		 printarMatriu(pepita);
		 System.out.println(nova[0][8]);
		 
	}
	
	public static void printarPersonatge(String st, int val) {
		System.out.println("El personatge "+st+" té "+val+" punts");
	}
	
	public static void printarMatriu(int[][] mat) {
		for(int i=0; i<mat.length; i++) {
			 for(int j=0; j<mat[0].length; j++) {
				 System.out.printf(mat[i][j]+" ");
			 }
			 System.out.println();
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
	
	
	
}
