package oops;

public class Animal {
	public void eat() {
		System.out.println("I am eating");
	}
	public static void main(String[] args) {
		//System.out.println("1");
		Animal obj=new Animal();
		obj.eat();
		obj.run();
		
	}
	public void run() {
		System.out.println("I am running");
	}

}
