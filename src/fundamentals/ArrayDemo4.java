package fundamentals;
//find the largest numbers in an array
public class ArrayDemo4 {

	public static void main(String[] args) {
		int [] num= {60,55,88,23,57,20};
		int large=num[0];
		int small=num[0];
		int secondlarge=num[0];
		int thirdLarge=num[0];
		for(int i=0;i<=num.length-1;i++) {
			if(num[i]>large) {
				large=num[i];
			}
			if(num[i]<large && num[i]>small) {
				secondlarge=num[i];
			}
			if(num[i]<secondlarge&&num[i]>small) {
				thirdLarge=num[i];
				
			}
			if(num[i]<small) {
				small=num[i];
			}
				
		}
		System.out.println("The largest number in array " +large);
		System.out.println("The second largest number in array " +secondlarge);
		System.out.println("The small number in array " +small);
		System.out.println("The third largest number in array " + thirdLarge);

	}

}
