package pattern_Based_Series;

public class Pattern_Number {

	
	public static void main(String[] args) {
		
	}
	
	/*
	
	10. Series: 1, 4, 9, 16, ... (i^2)
java
Copy
Edit
for (int i = 1; i <= 10; i++) {
    System.out.print((i * i) + " ");
}
11. Series: 2, 6, 12, 20, 30, 42...
java
Copy
Edit
// i*(i+1)
for (int i = 1; i <= 10; i++) {
    System.out.print((i * (i + 1)) + " ");
}
12. Series: 1, 3, 6, 10, 15...
java
Copy
Edit
// Sum of first n natural numbers
int sum = 0;
for (int i = 1; i <= 10; i++) {
    sum += i;
    System.out.print(sum + " ");
}
13. Series: 1, 2, 4, 8, 16... (2^i)
java
Copy
Edit
for (int i = 0; i < 10; i++) {
    System.out.print((int)Math.pow(2, i) + " ");
}
🧮 Miscellaneous Series
14. Series of Palindromic Numbers
java
Copy
Edit
public static boolean isPalindrome(int n) {
    int rev = 0, temp = n;
    while (n > 0) {
        rev = rev * 10 + n % 10;
        n /= 10;
    }
    return rev == temp;
}

for (int i = 1; i <= 200; i++) {
    if (isPalindrome(i))
        System.out.print(i + " ");
}
15. Series of Armstrong Numbers (1 to 1000)
java
Copy
Edit
for (int i = 1; i <= 1000; i++) {
    int n = i, sum = 0, temp = n;
    int digits = String.valueOf(n).length();
    while (n > 0) {
        sum += Math.pow(n % 10, digits);
        n /= 10;
    }
    if (sum == temp)
        System.out.print(temp + " ");
}

	
	
	
	
	
	
	
	
	
	*/
}
