package sets;

import java.util.Comparator;

public class SortByEmpIDComparator implements Comparator<Employee>{

	@Override
	public int compare(Employee e1, Employee e2) {
		// TODO Auto-generated method stub
		return e1.getEmpid()-e2.getEmpid();	
	}

}
