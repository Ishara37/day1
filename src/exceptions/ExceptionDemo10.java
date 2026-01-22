package exceptions;

import java.util.Scanner;
//throws is used for declaring exception
//throws is used ducking exception

public class ExceptionDemo10 {
		static String takeInput() throws Exception{
			Scanner scanner=new Scanner(System.in);
			System.out.println("Enter the name ");
			String enterName=scanner.next();
			if(enterName.equals("Subodh")) {
				Exception exception=new Exception();
				throw exception;
			}
			else return enterName;
			
		}
		
		public static void main(String[]args) {
			String enterName=null;
			try {
			enterName=takeInput();
				
			}
			catch(Exception e) {
				System.out.println(e.getMessage());
				return;
			}
		
		System.out.println("Welcome ====="+enterName);

	}
}

