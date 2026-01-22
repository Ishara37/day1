package classobject;
//Assignment 3
public class Books{
	String title="Untitle";
	String author="Unknown";
	double price=0.0;
	
	Books(){ //default constructor
		
	}
	
	Books(String title,String author, double price){ //Parameterised constructor
		this.title=title;
		this.author=author;
		this.price=price;

	}
	Books(String title,String author){
		this.title=title;
		this.author=author;
		
	}

	@Override
	public String toString() {
		return "Books [name=" + title + ", autherName=" + author + ", price=" + price + "]";
	}
	
	

}
