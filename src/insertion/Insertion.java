package insertion;

public class Insertion {
	static void insertionSort(int arr[]){
	for (int i=0;i<arr.length-1;i++) {
		for(int j= i+1;j>0;j--)
			
			
		{
			if(arr[j]<arr[j-1])
			{
				int temp=arr[j];
	            arr[j]=arr[j-1];
             	arr[j-1]=temp;
			}
             	else {
             		break;
             		
             	}
			}
		}
	}
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
	        int[] arr = {5, 3,1};

	        insertionSort(arr);

	        // Print sorted array
	        for (int num : arr) {
	            System.out.print(num + " ");
	}

}


	
		
	}
