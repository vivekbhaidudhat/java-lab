class funover{
	public static void main(String args[]){
		add();
		add(10,23);
	}
	static void add(){
		System.out.println("function overload");
	}
	static void add(int b,int c){
		System.out.println("sum of b and c : " + (b+c) );
	}
}