package sets;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Dog1Main {

	public static void main(String[] args) {
		List<Dog1> dogs=new ArrayList<>();
		Dog1 d1=new Dog1("Tommy",16);
		Dog1 d2=new Dog1("Bobby",19);
		Dog1 d3=new Dog1("Tommy",21);
		Dog1 d4=new Dog1("Bobby",41);
		
        dogs.add(d1);
        dogs.add(d2);
        dogs.add(d3);
        dogs.add(d4);
        
 Collections.sort(dogs,new Dog1SortByIdComparator());
  System.out.println(dogs);


	}

}
