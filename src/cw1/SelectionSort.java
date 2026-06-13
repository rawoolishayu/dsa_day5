package cw1;

public class SelectionSort {
	
	public static void main(String args[]) {
		int arr[] = {65, 25, 12, 22, 11};
		System.out.println("Array before sort:");
		printArray(arr);
		selSort(arr);
	}
	public static void printArray(int arr[]) {
		for (int i = 0;i<arr.length;i++) {
			System.out.print(arr[i]+" ");
		}
		System.out.println();
	}
	public static void selSort(int arr[]) {
		int pass = 0;
		for (pass=0;pass<arr.length-1;pass++) {
			System.out.println("Pass "+(pass+1)+":");
			int minIndex = pass;
			for (int i = minIndex+1;i<arr.length;i++) {
				System.out.println("Comparing "+arr[i]+" and "+arr[minIndex]+":");
				if (arr[minIndex]>arr[i]) {
					minIndex = i;
				}
				System.out.println(arr[minIndex]+" is the minimum");
			}
			if (minIndex!=pass) {
				int temp = arr[minIndex];
				arr[minIndex] = arr[pass];
				arr[pass] = temp;
			}
			System.out.println("Array after Pass "+(pass+1)+":");
			printArray(arr);
		}
		System.out.println("Array after sorting:");
		printArray(arr);
	}

}
