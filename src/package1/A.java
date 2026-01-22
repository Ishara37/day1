package package1;

public class A {
private int p=10; //direct access within the class//no direct access from outside
int q=20; //default access within package (directly)Package1 i.e in class A and Class B
protected int r=30; //access outside the package but only by child class
public int s=40; //from anywhere in application


public static void main(String[]args) {
	A obj=new A();
	System.out.println(obj.p);
	System.out.println(obj.q);
	System.out.println(obj.r);
	System.out.println(obj.s);
}
}
