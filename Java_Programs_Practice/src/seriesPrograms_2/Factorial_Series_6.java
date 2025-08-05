package seriesPrograms_2;

public class Factorial_Series_6 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		// 1! 2! 3! ...
		int fact = 1;
		for (int i = 1; i <= 5; i++) {
		    fact *= i;
		    System.out.print(fact + " ");
		}
	}

}
