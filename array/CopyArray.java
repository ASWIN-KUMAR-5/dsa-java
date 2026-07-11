package array;

public class CopyArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int[] arr = {1,2,3,4,5};
		int[] brr = new int[arr.length];
		
		for(int i=0;i<arr.length;i++) {
			brr[i]=arr[i];
		}
		
		System.out.println("Copied Array");
		for(int i=0;i<brr.length;i++) {
			System.out.print(brr[i]+" ");
		}
	}
}
