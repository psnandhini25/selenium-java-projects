package variables;

public class ThisKeyword {
//	outside method called instance/global variable
//	inside an method is called local
//	if global and local variable is same then use this keyword to call global vARIBALE
	int r; //--->0 will get store
	void subraction(int a,int b) {
//		int r;
		this.r=5;
		System.out.println(a-b+r);
	}
	public static void main(String[] args) {
		 ThisKeyword var =new ThisKeyword();
	     var.subraction(20,25);
	     
	}
}
