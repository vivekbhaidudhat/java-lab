class task{
	public static void main(String args[]){
		arr(12,23,3,100,7,100,150,100);
	}
	static void arr(int...v){
		int sum=0;
		int count=0;
		int dis;
		for(int r : v){
			if(r >= 100){
				sum+=r;
				count++;
			}
		}
		System.out.println("total item     : " + count);
		System.out.println("amount         : " + sum);
		dis = sum ;
		dis=dis/10;
		System.out.println("total discount : " + dis);
		sum=sum-dis;
		System.out.println("total amount   : " + sum);

		
		
	}
}