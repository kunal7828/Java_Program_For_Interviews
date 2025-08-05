package pattern_Based_Series;

public class Pattern_Reverse_Forward_Interview_1 {
	
	public static void main(String[] args) {
        int n = 5; // number of rows
        for (int i = 1; i <= n; i++) {
            System.out.print((n - i + 1) + " "); // first number: 5→1
            System.out.print(i);                // second number: 1→5
            System.out.println();
        }
    }


}

/*

Great — your image shows a pattern like this:

5 1
4 2
3 3
2 4
1 5
Here, in each row:

The first number counts down from 5 to 1.

The second number counts up from 1 to 5.

Here’s the Java program to print exactly that:

public class PatternReverseForward {
    public static void main(String[] args) {
        int n = 5; // number of rows
        for (int i = 1; i <= n; i++) {
            System.out.print((n - i + 1) + " "); // first number: 5→1
            System.out.print(i);                // second number: 1→5
            System.out.println();
        }
    }
}
✅ Output:

5 1
4 2
3 3
2 4
1 5




*/