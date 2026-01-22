package sets;

import java.util.Objects;

public class HashCodeDemo3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String str1=new String("isha");//in heap
		String str2="isha";//string pool
		
		//same hashcode for same content //String is the property of java//same hashcode  comparing 
		System.out.println(str1.hashCode());
		System.out.println(str2.hashCode());
		System.out.println(str1.equals(str2));
		
		
		Dog d1=new Dog();
		Dog d2=new Dog();
		d2.price=300;
		
		System.out.println(d1.equals(d2));
		//if equals() returns true then their hashcode is same
		
		System.out.println(d1.hashCode());
		System.out.println(d2.hashCode());
		
		

	}

}
class Dog{
	String name="jacky";
	int price=200;
	
	//indicating name 
	@Override
	public int hashCode() {
		return Objects.hash(name);
	}
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Dog other = (Dog) obj;
		return Objects.equals(name, other.name);
	}
	 
	 
	
	
}
