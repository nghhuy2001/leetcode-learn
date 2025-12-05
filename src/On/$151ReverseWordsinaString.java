package On;

import java.util.Arrays;

public class $151ReverseWordsinaString {
	public static String reverseWords(String s) {
		s = s.trim();
		String[] sArr = s.split(" ");
		StringBuilder sb = new StringBuilder();
		for (int i = sArr.length - 1; i >= 0; i--) {
			if(sArr[i].equals("")) continue;
			sb.append(sArr[i]);
			if(i>0) sb.append(" ");
		}
		return sb.toString();
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s = "a good   example";
		System.out.println(reverseWords(s));
	}

}
