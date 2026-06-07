package variables;

public class Overloadconstructor {
	public Overloadconstructor(int k){
		this.k=k;
	}
	public Overloadconstructor(String name){
		this.name=name;
	}
	public Overloadconstructor(int k,String name){
		this.k=k;
        this.name=name;
	}
	int k ;
	String name;
	public void display() {
		System.out.println(k);
		System.out.println(name);
		System.out.println(k+"-"+name);
	}
	public static void main(String[] args) {
//		Overloadconstructor ls=new Overloadconstructor(5);
//		ls.display();
//		Overloadconstructor ls1=new Overloadconstructor("Nandhini");
//		ls1.display();
		Overloadconstructor ls2=new Overloadconstructor(5,"Nandhini");
		ls2.display();
	}

}
