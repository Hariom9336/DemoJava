package oops;

public class Animal2 {
	String color;
	int age;
	void intObj(String c, int a) {
		color=c;
		age=a;
	}
	void display() {
		System.out.println(color+" "+age);
	}
	public static void main(String[] args) {
       Animal2 obj=new Animal2();
//       obj.color="black";
//       obj.age=10;
       
       obj.intObj("black",20);
       obj.display();
       
     //  System.out.println(obj.color+" "+obj.age);
	}

}
