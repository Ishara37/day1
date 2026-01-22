package collections;

import java.util.Comparator;

public class SortByIDComparator implements Comparator <Employee>{

	@Override
	public int compare(Employee o1, Employee o2) {
		// TODO Auto-generated method stub
		return o1.getEmpid()-o2.getEmpid();	
		
	}

}
