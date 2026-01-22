package exceptions;

public class ExceptionDemo2 {

			public static void main(String[] args) {
				 

				System.out.println(100/10);
				try {
				//System.out.println("this line will execute");
				System.out.println(100/0);//Exception throw
				System.out.println("this line will not execute");
				}
				catch(Exception ex) {
					System.out.println("Exception came and handeled");
				}
				
				System.out.println(100/50);
				System.out.println("end of program");

			}

		

}
		 

	


