package sets;

public class Dog1 {
	String name;
	int id;
	
	Dog1(String name, int id){
		this.name=name;
		this.id=id;
		
	}

	@Override
	public String toString() {
		return "Dog1 [name=" + name + ", id=" + id + "]";
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}
	
	

}
