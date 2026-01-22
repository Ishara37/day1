package fundamentals;
//average of 10 numbers;
public class AverageForLoop {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		double average = 0;
		double sum=0;
		for(int i=1;i<=10;i++) {
			sum=sum+i;
			average=sum/10;
			
			
		}
		
System.out.println("The average of 10 number is " +average);
	}

}
