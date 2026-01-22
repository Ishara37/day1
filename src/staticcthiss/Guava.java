package staticcthiss;

public class Guava {
	
	String  color="red";
	int num=4;
	public Guava() {
		
	}
	public Guava(String color, int num) {
		super();
		this.color=color;
		this.num=num;
	}
	public void show() {
		String  color="green";
		System.out.println(this);//red //purple
		System.out.println(color);//green //purple
		System.out.println(this.color);//red //purple
		System.out.println(num);//4//7
		System.out.println(this.num);//4//7
	}
public static void main(String[]args) {
	Guava gg= new Guava();
	gg.show();
	System.out.println("8888888888888888888888");//88888
	Guava gg1= new Guava("purple",7); 
	gg1.show();
	
	
}
@Override
public String toString() {
	return "Guava [color=" + color + ", num=" + num + "]";
}

}
