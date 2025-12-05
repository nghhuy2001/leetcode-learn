package top_150_interviews;

public class $28_Find_the_Index_of_the_First_Occurrence_in_a_String {
	public static int strStr(String haystack, String needle) {
		return haystack.indexOf(needle);
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String haystack = "leetcode", needle = "leeto";
		System.out.println(strStr(haystack, needle));
	}

}
