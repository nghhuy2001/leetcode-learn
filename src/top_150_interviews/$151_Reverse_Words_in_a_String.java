package top_150_interviews;

public class $151_Reverse_Words_in_a_String {
	public static String reverseWords(String s) {
		s = s.trim();
		String[] arr = s.split(" ");
		StringBuilder sb = new StringBuilder();
		for (int i = arr.length - 1; i >= 0; i--) {
			if(arr[i].equals("")) continue;
			sb.append(arr[i]);
			if(i!=0) {
				sb.append(" ");
			}
		}
		
		return sb.toString();
	}

	public static void main(String[] args) {
		String s = "  hello world  ";
		System.out.println(reverseWords(s));

	}

}
