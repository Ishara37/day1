package fundamentals;

public class ArrayDemo5 {
	//want to generate table of numbers in array
//5*1,5*2,5*3,
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] nums= {5,7,10};
		
		for(int i=0;i<=2;i++) {
			
			for(int j=1;j<=10;j++) {
				
			int mul=nums[i]*j;
			System.out.println(nums[i]+ "*"+j+"=" +mul);
			
			}
			
			
		}

	}

}
