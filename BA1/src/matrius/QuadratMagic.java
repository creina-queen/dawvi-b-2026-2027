package matrius;

import java.util.Scanner;

public class QuadratMagic {
// Resolt per GERARD
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		int k = sc.nextInt();

		for (int a = 0; a < k; a++) {

			int[][] matriu = omplirMatriu(sc, 3, 3);

			boolean iguals = true;

			boolean[] vists = new boolean[10];
			for (int i = 0; i < matriu.length; i++) {
				for (int j = 0; j < matriu[0].length; j++) {
					int num = matriu[i][j];
					if (num < 1 || num > 9 || vists[num]) {
						iguals = false;
						break;
					}
					vists[num] = true;
				}

			}
			int suma = 0;

			for (int i = 0; i < 1; i++) {
				for (int j = 0; j < matriu[0].length; j++) {
					suma += matriu[i][j];
				}

			}

			if (iguals) {
				for (int i = 0; i < matriu.length; i++) {
					int sumav = 0;
					for (int j = 0; j < matriu[0].length; j++) {
						sumav += matriu[i][j];
					}
					if (sumav != suma) {
						iguals = false;
						break;
					}

				}

			}
			if (iguals) {
				for (int j = 0; j < matriu[0].length; j++) {
					int sumav = 0;
					for (int i = 0; i < matriu.length; i++) {
						sumav += matriu[i][j];
					}
					if (sumav != suma) {
						iguals = false;
						break;
					}

				}

			}
			if (iguals) {
				int sumav = 0;
				for (int i = 0; i < matriu.length; i++) {
					sumav += matriu[i][i];
				}
				if (sumav != suma) {
					iguals = false;
				}
			}
			if (iguals) {
				int sumav = 0;
				for (int i = 0; i < matriu.length; i++) {
					sumav += matriu[i][2 - i];
				}
				if (sumav != suma) {
					iguals = false;
				}
			}

			if (iguals) {
				System.out.println("SI");
			} else {
				System.out.println("NO");
			}

		}

	}

	public static int[][] omplirMatriu(Scanner sc, int fila, int col) {

		int[][] mat = new int[fila][col];

		for (int i = 0; i < mat.length; i++) {
			for (int j = 0; j < mat[0].length; j++) {
				mat[i][j] = sc.nextInt();
			}
		}
		return mat;
	}

}
