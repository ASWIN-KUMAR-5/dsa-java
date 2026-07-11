package array;

public class EvenOddCount {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int[] arr = {1,2,3,4,5,6};
		int eCount=0,oCount=0;
		
		for(int i=0;i<arr.length;i++) {
			if(arr[i]%2==0) {
				eCount++;
			}else {
				oCount++;
			}
		}
		
		System.out.println("Even Count: "+eCount);
		System.out.println("Odd Count: "+oCount);
	}
}
