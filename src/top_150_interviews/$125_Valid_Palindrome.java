package top_150_interviews;

public class $125_Valid_Palindrome {

	public static boolean isPalindrome(String s) {
		s = s.toLowerCase();
		int left = 0, right = s.length() - 1;
		while (left < right) {
			if (!Character.isLetterOrDigit(s.charAt(left))) {
				left++;
				continue;
			}
			if (!Character.isLetterOrDigit(s.charAt(right))) {
				right--;
				continue;
			}
			if (s.charAt(left) != s.charAt(right))
				return false;

			left++;
			right--;
		}
		return true;
	}

	public static boolean isChar(char c) {
		if (c >= 'A' && c <= 'Z' || c >= 'a' && c <= 'z') {
			return true;
		}
		return false;
	}

	public static void main(String[] args) {
		String s = "0P";
		System.out.println(isPalindrome(s));

	}

}
