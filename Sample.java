class Serve 
{
	public static void main(String[] args) 
	{
		int[] arr={6,9,1,3,5};
		int left=0;
		int right=arr.length-1;
		while(left < right)
		{
			arr[left]= arr[left]+arr[right];
			arr[right]=arr[left]-arr[right];
			arr[left]=arr[left]-arr[right];
		}
		for(int num : arr)
		{
			System.out.print(num + " ");
		}
	}
}
