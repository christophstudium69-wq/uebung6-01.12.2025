package h1;

public class H1_main {
	public static void main(String[] args) {
		int[] a = {1,2,3,4};
		int[] b = {4,3,2,1};
		int[] c = {2,4,6};
		int[] d = {6,4,9};
		System.out.println(isMirrorArray(b,a));
		System.out.println(isMirrorArray(c,d));
	}
	public static boolean isMirrorArray(int[] a, int[] b) {
		for (int i = 0; i < a.length; i++) {
			for (int j = b.length-1; j > 0; j--) {
				if (a[i] != b[j]) {
					return false;
				}
				i++;
			}
		}
		return true;
	}
}
