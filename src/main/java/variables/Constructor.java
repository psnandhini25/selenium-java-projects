package variables;

public class Constructor {
//Constructor method used to initilize object
//	class name and constructor name should same
//	no return type
//	default and parameter constructor
//	public, private and default access
	int a;
	String college;
	float height;
	double weight;
	long num;
	boolean TF;
	void display() {
		System.out.println(a+" "+college);
		System.out.println(height+" "+weight);
		System.out.println(num+" "+TF);
}
	public static void main(String[] args) {
		Constructor ps = new Constructor();
		ps.display();
	}
}


//package episode7;
//
//public class LearnConstructor {
//	
//	/*
//	 * public LearnConstructor() { this.x = 1000; }
//	 */
//	
//	
//	protected LearnConstructor(int x) {
//		this.x = x;
//	}
//	public LearnConstructor(int x, String s) {
//		this.x = x;
//		this.name = s;
//	}
//	
//	int x;
//	String name;
//	
//	void display() {
//		System.out.println(x+ "--> "+ name);
//	}
//	public static void main(String[] args) {
//		LearnConstructor ls = new LearnConstructor(1000);
//		ls.display();
//		LearnConstructor ls1 = new LearnConstructor(100, "LetCode");
//		ls1.display();
//	}
//
//}

//package episode7;
//
//public class CallConstructor {
//	
//	public static void main(String[] args) {
//		LearnConstructor ls = new LearnConstructor(100, "");
//		ls.display();
//	}
//
//}