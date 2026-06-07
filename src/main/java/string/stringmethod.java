package string;

public class stringmethod {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 String str = "  Selenium Java  ";

	        System.out.println("Original String : " + str);

	        // length()
	        System.out.println("Length : " + str.length());

	        // trim()
	        System.out.println("Trim : " + str.trim());

	        // equals()
	        System.out.println("Equals : " + str.trim().equals("Selenium Java"));

	        // equalsIgnoreCase()
	        System.out.println("Equals Ignore Case : "
	                + "JAVA".equalsIgnoreCase("java"));

	        // contains()
	        System.out.println("Contains : "
	                + str.contains("Java"));

	        // substring()
	        System.out.println("Substring : "
	                + str.substring(2,10));

	        // charAt()
	        System.out.println("Char At : "
	                + str.charAt(2));

	        // replace()
	        System.out.println("Replace : "
	                + str.replace("Java","SQL"));

	        // split()
	        String skills = "Java,Selenium,SQL";

	        String arr[] = skills.split(",");

	        System.out.println("Split :");
	        for(String s : arr) {
	            System.out.println(s);
	        }

	        // toUpperCase()
	        System.out.println("Upper Case : "
	                + str.toUpperCase());

	        // toLowerCase()
	        System.out.println("Lower Case : "
	                + str.toLowerCase());

	        // startsWith()
	        System.out.println("Starts With : "
	                + str.trim().startsWith("Selenium"));

	        // endsWith()
	        System.out.println("Ends With : "
	                + str.trim().endsWith("Java"));

	        // isEmpty()
	        String empty = "";
	        System.out.println("Is Empty : "
	                + empty.isEmpty());
	    }
	}
	