package seriesPrograms_2;

public class Reverse_Fibonacci_Series_9 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		// Reverse Fibonacci of 10 terms
		int n = 10;
		int[] fib = new int[n];
		fib[0] = 0; fib[1] = 1;
		for (int i = 2; i < n; i++)
		    fib[i] = fib[i - 1] + fib[i - 2];
		for (int i = n - 1; i >= 0; i--)
		    System.out.print(fib[i] + " ");

	}

}

