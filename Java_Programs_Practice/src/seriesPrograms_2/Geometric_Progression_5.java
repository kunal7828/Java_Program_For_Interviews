package seriesPrograms_2;

public class Geometric_Progression_5 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		// a, a*r, a*r^2 ...
		int a = 2, r = 3;
		for (int i = 0; i < 10; i++) {
		    System.out.print((int)(a * Math.pow(r, i)) + " ");
		}


	}

}
