package On;

public class $28FindtheIndexoftheFirstOccurrenceinaString {
	public static int strStr(String haystack, String needle) {
		int index = haystack.indexOf(needle);
		return index;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String haystack = "sabutsa", needle = "sad";
		System.out.println(strStr(haystack, needle));
	}

}
