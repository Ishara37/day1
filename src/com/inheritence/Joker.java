package com.inheritence;

public class Joker {
	public void dance() {
		System.out.println("Joker can dance");
	}


 public static class BigJoker extends Joker{
	public void dance() {
	System.out.println("Big Joker dances better");
	}
	
	public void hey() {
		dance();
		this.dance();
		super.dance();
	
	

	}
public static void main (String[] args) {
	BigJoker bj=new BigJoker();
	bj.hey();
}

}
}
 
 
 