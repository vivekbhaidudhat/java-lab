class funoverfloat{
	public static void main(String args[]){
		add();
		add(10,23.23f);
	}
	static void add(){
		System.out.println("function overload with floting number");
	}
	static void add(int b,float c){
		System.out.println("sum of b and c : " + (b+c) );
	}
}