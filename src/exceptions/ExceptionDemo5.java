package exceptions;

public class ExceptionDemo5 {

	public static void main(String[] args) {
		try {
			String name=null;
			System.out.println(name.length());//null pointer exception
		}
		catch(ArithmeticException ex) { //ex will catch only arithmetic exception
			System.out.println("Exception came and handeled");
		}
		catch(Exception ex) { //ex will catch all exception
			System.out.println("Generic Exception came and handeled");
		}
		 finally {
			 
				System.out.println("always excute");
	

	}
		System.out.println("end of program");



}

	}


