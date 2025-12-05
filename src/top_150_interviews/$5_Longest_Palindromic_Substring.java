package top_150_interviews;

public class $5_Longest_Palindromic_Substring {

	public static String longestPalindrome(String s) {
		if (s == null || s.length() < 2)
			return s;
		int start = 0, end = 0;

		for (int i = 0; i < s.length(); i++) {
			int lenOld = expandFromCenter(s, i, i);
			int lenEven = expandFromCenter(s, i, i + 1);
			int len = Math.max(lenOld, lenEven);

			if (len > end - start) {
				start = i - (len - 1) / 2; // left tính từ  i
				end = i + len / 2; // right tính từ i  
			}

		}
		return s.substring(start, end+1);
	}

	public static int expandFromCenter(String s, int left, int right) {
		while (left >= 0 && right < s.length() && s.charAt(right) == s.charAt(left)) {
			left--;
			right++;
		}
		return right - left - 1;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s = "babad";
		System.out.println(longestPalindrome(s));
	}

}
