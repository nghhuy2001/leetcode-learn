package top_150_interviews;

public class $7_Reverse_Integer {
	public static int reverse(int x) {
		int newX = 0;
		int digit = 0;
		while(x != 0) {
			digit = x % 10;
			if (newX > Integer.MAX_VALUE / 10 || (newX == Integer.MAX_VALUE / 10 && digit > 7)) return 0;
	        if (newX < Integer.MIN_VALUE / 10 || (newX == Integer.MIN_VALUE / 10 && digit < -8)) return 0;
	        newX = newX * 10 + digit;
	        x /= 10;
		}
		return newX;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int x = -123;
		System.out.println(reverse(x));
	}

}
