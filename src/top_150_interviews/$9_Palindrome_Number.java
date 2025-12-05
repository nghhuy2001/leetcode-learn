package top_150_interviews;

public class $9_Palindrome_Number {
	public static boolean isPalindrome(int x) {
		if (x < 0 || x != 0 && x % 10 == 0)
			return false;
		int reverted = 0;
		while (x > reverted) {
			reverted = reverted * 10 + (x % 10);
			x = x / 10;
		}
		return reverted == x || reverted / 10 == x;
	}

	public static void main(String[] args) {
		// TODO Au to-generated method stub
		int x = 0;
		System.out.println(isPalindrome(x));
	}

}
