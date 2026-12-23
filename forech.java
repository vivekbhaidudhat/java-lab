class forech{
	public static void main(String args[]){
		arr(12,23,3,65,7,89);
	}
	static void arr(int...v){
		int sum=0;
		int count=0;
		for(int r : v){
			sum+=r;
			count++;
		}
		System.out.println(sum);
		System.out.println(count);
	}
}