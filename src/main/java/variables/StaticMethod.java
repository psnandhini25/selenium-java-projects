package variables;

public class StaticMethod {
//To call static method we don't need an object
//	this keyword not work inside static
//	we able to call variable inside a method only when variable is static
//	static always refer to class
	int a=10;
	public void eat() {
		System.out.println("eatwell");

	}
	public static void sleep() {
		System.out.println("sleepwell");

	}
	public static void main(String[] args) {
	StaticMethod ls=new StaticMethod();
	ls.eat();
	sleep();
	}
}

//package episode9;
//
//public class LearnStaticFunction {
//	
//	int a =10;
//	static public void displayName() {
////		System.out.println(this.a);
//		System.out.println("Koushik");
//	}
//	
//	
//	public static void main(String[] args) {
////		System.out.println(this.);
////		LearnStaticFunction ls = new LearnStaticFunction();
////		displayName();
//		
//		String a= "10";
//		String b = "10";
//		
//		int c = Integer.parseInt(a);
//		int d = Integer.parseInt(b);
//		System.out.println(c+d);
//		
//		
//		
//		
//	}
//	
//
//
//	
//
//}