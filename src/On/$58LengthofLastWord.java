package On;

public class $58LengthofLastWord {

	public static int lengthOfLastWord(String s) {
		s = s.trim();
		int last = s.lastIndexOf(" ") + 1;
		return s.substring(last).length();
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s = "luffy is still joyboy";
		System.out.println(lengthOfLastWord(s));
	}

}
