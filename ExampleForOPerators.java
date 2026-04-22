package day3;

public class ExampleForOPerators {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("-----Arithmetic operations----");
		
		int num1 = 30;
		int num2 = 40;
		System.out.println("Addition:" + (num1 + num2));
		System.out.println("Subtraction:" + (num1 - 12));
		System.out.println("Multiplication:"  + (num2 * 3));
		System.out.println("Division:" + (num2 / 10));
		System.out.println("Modulus:" + (num2 % 3));
		
		
		System.out.println("--------Assignment Operators-----");
		
		int x = 10;
		System.out.println(" Value of x ; " + x);
		x -=3; // x = x + 5
		
		
		System.out.println("--------Comparison Operators")
		
		int a = 10;
		int b = 20;
		
		System.out.println(a<b);//True
		System.out.println(a<=5);//False
		System.out.println(a>b);//True
		

	}

}
