package firstProgram;

public class Mobile {
//	need to set access modifier , return type, method name(parameter)
//	if we pass parameter we need to give value in main method
	public static void main (String[] args) {
		Mobile details = new Mobile();
		details.contact(8243898394L);
		details.contact("mukesh");
		String installation = details.install("facebook");
		System.out.println("download - " + installation);
	}
	public void contact(long number) {
		System.out.println("ravi number - " + number);
	}
	public void contact(String name) {
		System.out.println("contact - " + name);
	}
    public String install(String facebook) {
    	return "facebook";
    }
   
}
