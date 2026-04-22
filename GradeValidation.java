package day5;

public class GradeValidation {
	public static void main(String[] agrs) {
		char grade='C';
		switch(grade)
		{
		case 'A' : System.out.println("Excellent");
		break;
		case 'B' : System.out.println("Good");
		break;
		case 'C' : System.out.println("Poor");
		break;
		default : System.out.println("Invalid Grade");
		}
	}

}
