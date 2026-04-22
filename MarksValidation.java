package day4;

public class MarksValidation{
	public static void main(String[] args) {
		int marks=87;
		if(marks>=80 && marks<= 90)
		{
			System.out.println("Distinction");
			
		}
		
		else if (marks>=60 && marks<=80) {
			System.out.println("First Class");
		}
		else if(marks>=35 && marks<=59)
		{
			System.out.println(" Second Class");
		}
		
		else if(marks>=0 && marks<=34)
		{
			System.out.println(" Fail");
		}
		
		else
		{
			System.out.println("Invalid marks");
		}
	}
}

	






System.out.primtln("-------NUMBER IS POSITIVE OR NEGATIVE------");
n=15;
if(n>0)
{
	System.out.println("The number is positive");
}
else
{
	System.out.println("The number is negative");
}





System.out.println("------EVEN OR ODD NUMBER");
n=10;
if(n%2==0)
{
	System.out.println("Even Number");
}
else
{
	System.out.println("Odd Number");
}



