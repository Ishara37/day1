package fundamentals;

public class MarksCalculate {

	public static void main(String[] args) {
		double Physics=50;
		double Science=30;
		double Maths=89;
		double avg;
		avg=(Physics+Science+Maths)/3;
		
		System.out.println("The average is : "+avg);
		
		if(avg>75) {
			System.out.println("You got distinction");
		}
		else {
			System.out.println("You got no distinction");
		}
		 

	}

}
