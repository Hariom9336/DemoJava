package oops;

public class Animal1 {
	public void eat() {
		System.out.println("I am eating");
	}
	public static void main(String[] args) {
		Animal1 obj=new Animal1();
		obj.eat();
		obj.run();
		Birds ob=new Birds();
		ob.Fly();
	}
	public void run() {
		System.out.println("I am running");
	}

}
class Birds{
	void Fly() {
		System.out.println("I am flying");
	}
}
