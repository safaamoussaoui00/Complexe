package tp4ex1;

public class TestLambda {

	public static void main(String[] args) {
	Operation Addition =(a, b)->a+b;
	Operation Soustraction=(a, b)->a-b;
	Operation Multiplication=(a, b)->a * b;
	Operation Division=(a,b)->{
		if (b==0) {
			throw new ArithmeticException("Impossible c est une division par 0");
		}return a/b;
	};
    System.out.println("5 + 3="+Addition.claculer(5, 3));
    System.out.println("5 + 3="+Multiplication.claculer(5, 3));
    System.out.println("5 + 3="+Soustraction.claculer(5, 3));
    System.out.println("5 + 3="+Division.claculer(5, 3));
    
    try {
    	System.out.println("5/0= "+Division.claculer(5, 0));
    	
    }catch(ArithmeticException e) {
    	System.out.println(e.getMessage());
    	
    }
	}

}
