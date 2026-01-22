package interfaces;

public class Rectangle implements Area{

	@Override
	public int calculateArea(int length, int breadth) {
		
		return length*breadth;
	}

}
