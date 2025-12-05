package top_150_interviews;

public class $70_Climbing_Stairs {
	public static int climbStairs(int n) {
		if(n <= 2) return n;
		
		int one = 2; // f(2)
		int two = 1; // f(1)
		
		for(int i=3; i<=n; i++) {
			int curr = one + two; // f(n) = f(n-1) + f(n-2)
			two = one;
			one = curr;
			
		}
		return one; // f(n)
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int n = 3;
		System.out.println(climbStairs(n));
	}

}
