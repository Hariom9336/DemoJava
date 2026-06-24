package Inheitance;

class A{
	void showA(){
		System.out.println("a class method");
	}
}
public class B extends A {
	void showB() {
		System.out.println("b class method");
	}
	public static void main(String[] args) {
		A obj=new A();
		obj.showA();
		//obj.showB();
		B o=new B();
		o.showB();
	}

}
