package matrius;

import java.util.Scanner;

public class CuadradoAritmetico1 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int[][] mat = new int [3][3];
		
		for(int i = 0; i < mat.length; i++) {
			for(int k = 0; k < mat[0].length; k++) {
				mat[i][k] = sc.nextInt();
			}
		}
		boolean ar = true;

//		for(int i = 0; i < mat.length; i++) {
			for(int j = 0; j < mat[0].length; j++) {
				
				if((mat[1][j]-mat[0][j])+mat[1][j] != mat[2][j]) {
					ar = false;
				}

			}
		

		
//			}
		if(!ar) {
			System.out.println("no");
		}else if(ar) {
			System.out.println("si");
		}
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

}
