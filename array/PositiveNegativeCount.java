package array;

public class PositiveNegativeCount {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int[] arr = {1,-2,3,-4,5,-6};
		int pCount=0,nCount=0;
		
		for(int i=0;i<arr.length;i++) {
			if(arr[i]>0) {
				pCount++;
			}else {
				nCount++;
			}
		}
		
		System.out.println("Count of a Positive Number: "+pCount);
		System.out.println("Count of a Negative Number: "+nCount);
	}
}
