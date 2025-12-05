package top_150_interviews;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class $17_Letter_Combinations_of_a_Phone_Number {

	private static void backtrack(List<String> result, Map<Character, String> phoneMap, String digits, int index,
			StringBuilder current) {
		if (index == digits.length()) {
			result.add(current.toString());
			return;
		}

		String letters = phoneMap.get(digits.charAt(index));
		for (char c : letters.toCharArray()) {
			current.append(c);
			backtrack(result, phoneMap, digits, index + 1, current);
			current.deleteCharAt(current.length() - 1); // backtrack
		}
	}

	public static List<String> letterCombinations(String digits) {
		List<String> result = new ArrayList<>();
		if (digits == null || digits.length() == 0)
			return result;

		Map<Character, String> phoneMap = Map.of(
	            '2', "abc",
	            '3', "def",
	            '4', "ghi",
	            '5', "jkl",
	            '6', "mno",
	            '7', "pqrs",
	            '8', "tuv",
	            '9', "wxyz"
	    );


		backtrack(result, phoneMap, digits, 0, new StringBuilder());
		return result;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String digits = "23";
		System.out.println(letterCombinations(digits));
	}

}
