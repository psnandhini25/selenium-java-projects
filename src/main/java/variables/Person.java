package variables;

public class Person {
//static variable belong to class not an object..
//	if we create object 2nd time then static variable increment as per class 
//	instance variable belong to object
	static int x=10;
	int y=20;
	public void increment() {
		x++;
		y++;
		System.out.println("static:" +x+" nonstatic:" +y);
		
	}
	public static void main(String[] args) {
		Person mn = new Person();
		mn.increment();
		mn.increment();
		Person mn1 = new Person();
		mn1.increment();
		mn1.increment();
		Person mn2 = new Person();
		mn2.increment();


	}
}
