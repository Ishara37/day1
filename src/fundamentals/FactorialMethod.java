package fundamentals;

public class FactorialMethod {

	public static void main(String[] args) {
		factNum(4);
		

	}
	static void factNum(int no) {
		double fact=1;
		
		for(int i=1;i<=no;i++) {	
			
			fact=fact*i;
		
		}
		
		System.out.println(fact);
			 
			
		}
		
	
		
		
	}


