package h3;

public class H3_main {
	public static void main(String[] args) {
		int[] a = {1,2,3};
		int[] b = {1,2,4};
		int[] c = {1,3,2};
		int[] d = {1,2};
		int[] e = {1,2,3};
		int[] f = {1,1,2};
//		int[] h = {1,1,2,2};
//		int[] k = {1,1,2,2};
		System.out.println(compareArraysVal(f,f));
		
	}
	
	public static boolean compareArraysVal(int[] a, int[] b) {
		if (a.length != b.length) {
			return false;
		}
		int sumA = 0;
		for (int i = 0; i < a.length; i++) {
			sumA += a[i];
		}
		int sumB = 0;
		for (int j = 0; j < b.length; j++) {
			sumB += b[j];
		}
		if (sumA != sumB) {
			return false;
		}
		for (int x = 0; x < a.length; x++) {
			for (int y = 0; y < b.length; y++) {
				if (a[x] == b[y]) {
					a[x] = 0;
					b[y] = 0;
				}
			}
		}
		int sumA2 = 0;
		for (int i = 0; i < a.length; i++) {
			sumA2 += a[i];
		}
		int sumB2 = 0;
		for (int j = 0; j < b.length; j++) {
			sumB2 += b[j];
		}
		int beZero = sumA2 + sumB2;
		if (beZero != 0) {
			return false;
		}
		return true;
	}
}

// FAILURES:
//		for (int i = 0; i < a.length; i++) {
//			for (int j = 1; j < a.length; j++) {
//				if (a[i] == a[j]) {
//					for (int k = 0; k < b.length; k++) {
//						for (int l = 1; l < b.length; l++) {
//							if (b[k] == b[l]) {
//								if (a[i] != b[k]) {
//									return false; 
//								}
//							}
//						}
//					}
//				}
//			}
//		}
//			int cellA = 0;
//			int lengthA = a.length;
//			int[] doublesA;
//			doublesA = new int[lengthA];
//			
//			for (int x = 0; x < a.length; x++) {
//				
//				doublesA[cellA] += 1;
//				cellA++;
//			}