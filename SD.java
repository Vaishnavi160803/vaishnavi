class Sample 
{
	public static void main(String[] args) 
	{
		int[] arr={6,9,1,3,5};
		int left=0;
		int right=arr.length-1;
		while(left < right)
		{
			int temp = arr[left];
			arr[left]=arr[right];
			arr[right]= temp;
			left=left+1;
			right=right-1;
		}
		for(int num : arr)
		{
			System.out.print(num + " ");
		}
	}
}
