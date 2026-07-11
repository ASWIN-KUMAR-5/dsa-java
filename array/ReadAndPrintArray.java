package array;

import java.util.Scanner;

public class ReadAndPrintArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner scanner = new Scanner(System.in);
		
		System.out.print("Enter an array size:");
		int n = scanner.nextInt();
		
		int[] arr = new int[n];
		System.out.println("Enter "+n+" array elements");
		for(int i=0;i<n;i++) {
			arr[i] = scanner.nextInt();
		}
		
		System.out.println("The Array Elements are:");
		for(int i=0;i<n;i++) {
			System.out.print(arr[i]+" ");
		}
		
		scanner.close();
	}
}
