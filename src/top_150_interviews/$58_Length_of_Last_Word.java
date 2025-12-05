package top_150_interviews;

public class $58_Length_of_Last_Word {

	public static int lengthOfLastWord(String s) {
		s = s.trim();
		int count = 0;
		for(int i=s.length()-1; i>=0; i--) {
			if(s.charAt(i) == ' ') break;
			count++;
		}
		return count;
	}

	public static void main(String[] args) {
		String s = "luffy is still joyboy";
		System.out.println(lengthOfLastWord(s));

	}

}
