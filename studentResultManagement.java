import java.util.Scanner;

public class studentResultManagement {

	public static void main(String[] args) {
		
	
	
		Scanner sc =new Scanner(System.in);
		
		
		System.out.println("enter marks of sub1:");
		int sub1 =sc.nextInt();

		System.out.println("enter marks of sub2:");
		int sub2 =sc.nextInt();

		System.out.println("enter marks of sub3:");
		int sub3 =sc.nextInt();

		System.out.println("enter marks of sub4:");
		int sub4 =sc.nextInt();

		System.out.println("enter marks of sub5:");
		int sub5 =sc.nextInt();

	
		studentResultManagement obj1 = new studentResultManagement() ;
			obj1.calculateTotal(sub1 , sub2 , sub3 , sub4 , sub5);
		}

	
	
	

	
		
		public int calculateTotal(int sub1, int sub2, int sub3, int sub4, int sub5){
		
			
			int showResults=(sub1 + sub2 + sub3 + sub4 + sub5);
			System.out.println("showResults: " + showResults);
			return showResults;
		
		}

}




	


