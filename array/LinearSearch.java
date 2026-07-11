package array;

public class LinearSearch {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int[] arr = {7,2,8,5,1,9};
		int search=10;
		boolean isFound=false;
		
		for(int i=0;i<arr.length;i++) {
			if(arr[i]==search) {
				System.out.println("Search Element Found at position: "+ (i+1));
				isFound=true;
				break;
			}
		}
		
		if(!isFound) {
			System.out.println("Search Element Not Found");
		}
	}
}
