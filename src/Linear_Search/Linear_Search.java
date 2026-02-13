package Linear_Search;

public class Linear_Search {
	

	public static void main(String[] args) {
		
	int	arr[]= {1,2,3,4,5,6,};
		int key = 2;

		int index=linearsearch(arr,key);
		
		if(index!=-1)
			System.out.println("element is found:"+index);
		else
			
			System.out.println("element is not found");
	}
		static int linearsearch(int arr[],int key)
		{
		
		for(int i=0;i<arr.length;i++)
		{
			if (arr [i]==key) {
				return i;
			}
				
				
					
			}
		return -1;
		}
}
		
		
		
