package firstProgram;

public class MYCAR {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		CAR action = new CAR();
		boolean status = action.automatic();
		System.out.println(status);
		String drive= action.engine();
		System.out.println(drive);

	}

}
