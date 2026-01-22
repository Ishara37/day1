package sets;

import java.util.Comparator;

class Dog1SortByIdComparator implements Comparator<Dog1>{

	@Override
	public int compare(Dog1 d1, Dog1 d2) {
		// TODO Auto-generated method stub
		return Integer.compare(d1.id,d2.id);
		
	}
	

}
