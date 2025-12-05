package On;

public class $392IsSubsequence {
	public static boolean isSubsequence(String s, String t) {
//		int index = 0;
//		for(int i=0; i<t.length(); i++) {
//			if(t.charAt(i) == s.charAt(index)) {
//				index++;
//				if(index == s.length()) return true;
//			}
//		}
//		return false;
		
		for(int i = t.length()-1; i>=0; i--) {
			if(s.isEmpty()) return true;
			if(t.charAt(i) == s.charAt(s.length()-1)) {
				s = s.substring(0 , s.length()-1);
			}
		}
		return s.isEmpty();
		
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s = "a", t = "ahbgdc";
		System.out.println(isSubsequence(s, t));
	}

}
