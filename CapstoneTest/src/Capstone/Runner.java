package Capstone;

import java.util.Scanner;

public class Runner {
	
	public static void main(String[] args) {
		
		//basic instructions (need to be printed before user is prompted)
		//pattern assumes knowledge on how to do basic stitch
		//make sure that the stitch you use for the gauge measurement is the same as the stitch you use for the product
		//ALL MEASUREMENTS ARE DONE USING CENTIMETERS if inches are used, the sizing will be wrong
		//patterns will use US terms
		//patterns will be most accurate with basic stitches that are the same each row (ex. single crochet, double crochet)
		
		
		Headband h1 = new Headband(18, 12, 30, 3, 1);
		h1.pattern();
		
		
		Scarf s1 = new Scarf(18, 12, 100, 17, 1);
		s1.pattern();
		
		Sweater w1 = new Sweater(15, 8, 45, 38, 7, 22, 50, 30, 1);
		w1.pattern();
		
		
	}
	
	public static void headband(){
		
		Scanner scanner = new Scanner(System.in);
		
		Headband h1 = new Headband(2.5, 2.3, 30, 4, 1);
		
	}

}
