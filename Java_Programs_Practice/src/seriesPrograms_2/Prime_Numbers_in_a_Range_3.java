package seriesPrograms_2;

public class Prime_Numbers_in_a_Range_3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		//2. Prime Numbers in a Range
		
		
		for (int i = 2; i <= 50; i++) {
		    boolean isPrime = true;
		    for (int j = 2; j <= i / 2; j++) {
		        if (i % j == 0) {
		            isPrime = false;
		            break;
		        }
		    }
		    if (isPrime) System.out.print(i + " ");
		}


	}

}
