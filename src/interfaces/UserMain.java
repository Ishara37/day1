package interfaces;
//you cannot create object of an interface but can create reference of it.
// reference of interface can point implementation class objects

public class UserMain {

	public static void main(String[] aha) {
		
		//Rectangle rectangle = new Rectangle();
		
		//Area area1 =new Area();
		
		Area area=new Rectangle();
		System.out.println (area.calculateArea(4, 5));
		
		area= new Square();
		System.out.println (area.calculateArea(4, 6));
		System.out.println (area.calculateArea(6, 6));
		int areaofSquare=area.calculateArea(4, 5);
		if(areaofSquare==0) {
			System.out.println("It is not a square");
		}
		
		
		
		 

	}

}
