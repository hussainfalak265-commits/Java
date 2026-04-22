package day5;

public class LoginValidation 
{
	public static void main(String[] args)
	{
		String id = "admin";
		int password=1234;
		if(id=="admin")
		{
			System.out.println("Userid is valid");
			if(password ==12345)
			{
				System.out.println(" password is valid");
				System.out.println(" Login Successful");
			}
			else
			{
				System.out.println(" password is invalid");
				System.out.println(" Login Unsuccessful");
			}
		}
		
		else
		{
			System.out.println(" userid is invalid");
			System.out.println(" Login Unsuccessful");
		}
	}
}

