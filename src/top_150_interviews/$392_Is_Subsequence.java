package top_150_interviews;

public class $392_Is_Subsequence {

	public static boolean isSubsequence(String s, String t) {
		for(int i=t.length()-1; i>=0; i--) {
			if(s.isEmpty()) return true;
			if(t.charAt(i) == s.charAt(s.length()-1)) {
				s = s.substring(0, s.length()-1);
			}
		}
		return s.isEmpty();
	}

	public static void main(String[] args) {
		String s = "b", t = "abc";
		System.out.println(isSubsequence(s, t));

	}

}
