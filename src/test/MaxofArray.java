package test;

public class MaxofArray {

	public static void main(String[] args) {
		int arry[]= {8,20,4,5,77};
		int maxnum=arry[0];
		for(int i=1;i<=arry.length-1;i++)
		{
			if(maxnum<arry[i]) {
				maxnum=arry[i];
			}
		}
		
	System.out.println("The max number is "+ maxnum);

	}

}
