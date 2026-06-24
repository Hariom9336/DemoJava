package Constructors;

public class Test {
	
//	int i;
//	String s;
//	Test(){
//		System.out.println("No arg constructs");
//	}
//	public static void main(String[] args) {
//		Test t=new Test();
//		//System.out.println(t . i+" "+t.s);
//	}

	
	
	
	Test(int a){
		System.out.println("Parametrized constructor");
	}
	public static void main(String[] args) {
		Test t=new Test(10);
	}
}
