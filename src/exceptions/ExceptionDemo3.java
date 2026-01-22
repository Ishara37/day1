package exceptions;

public class ExceptionDemo3 {

	public static void main(String[] args) {						 
						try {
							String name=null;
							System.out.println(100/0);
							System.out.println(name.length());//null pointer exception
							
							System.out.println(100/10);
							
							System.out.println(100/50);
							System.out.println("end of program");
						}
						catch(ArithmeticException ex) { //ex will catch only arithmetic exception
							System.out.println("Exception came and handeled");
						}
						catch(Exception ex) { //ex will catch all exception
							System.out.println("Generic Exception came and handeled");
						}
						 
						 
						System.out.println("end of program");

					}

				

		 


	}


