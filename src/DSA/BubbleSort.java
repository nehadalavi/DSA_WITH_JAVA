package DSA;

import java.util.Arrays;

public class BubbleSort {
	
	static void bubble(int arr[]) {
		for(int i=0;i<arr.length;i++) {
			for(int j=1;j<arr.length-i;j++) {
				//element j is less than previous j element then swap it
				if(arr[j]<arr[j-1]) {
					//swap
					int temp=arr[j];
					arr[j]=arr[j-1];
					arr[j-1]=temp;
					
					
				} 
			}
		}
	}

	public static void main(String[] args) {
		int arr[]= {7,6,5,4,3,2,1,0};
		
		bubble(arr);
		System.out.println(Arrays.toString(arr));
		

	}

}
