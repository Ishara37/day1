package interfaces;

public class Square implements Area{

	@Override
	public int calculateArea(int length, int breadth) {
		if(length==breadth) {
			return length*breadth;
			
		}
		
		 return 0;
	}

}

