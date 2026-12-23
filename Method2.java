// RETURN TYPE , NO PARAMETERS //

public class Method2 {

	public static void main(String[] args) {
		
		Method2 obj1 =new Method2();
		obj1.greet();
		System.out.println("from line 9  " + obj1.greet());
	}
		
		
	
		
	public String greet() {
		System.out.println("METHOD-2");
		return "welcome";

	}

}
