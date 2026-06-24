package Inheitance;

class D{
	void showD() {
		System.out.println("D class method");
	}
}
public class C extends D {
	void showC() {
		System.out.println("C class method");
	}
}
class E extends C{
	void showE() {
		System.out.println("E class method");
	}
	public static void main(String[] args) {
		D obj=new D();
		obj.showD();
		
		C ob=new C();
		ob.showC();
		
		E o=new E();
		o.showE();
		o.showD();
		o.showC();
	}
	}
