package array;

public class SecondSmallest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int[] arr = {8,2,8,4,3,1,1};
		int smallest=arr[0],secondSmallest=arr[0];
		
		for(int i=0;i<arr.length;i++) {
			if(arr[i]<smallest) {
				secondSmallest = smallest;
				smallest = arr[i];
			}
			
			else if(arr[i]<secondSmallest && arr[i]!=smallest) {
				secondSmallest=arr[i];
			}
		}
		
		System.out.println("Second Smallest: " + secondSmallest);
	}
}
