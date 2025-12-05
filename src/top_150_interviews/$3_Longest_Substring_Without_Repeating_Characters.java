package top_150_interviews;

import java.util.HashSet;
import java.util.Set;

public class $3_Longest_Substring_Without_Repeating_Characters {
	public static int lengthOfLongestSubstring(String s) {
		int left = 0;
		int len = 0;
		Set<Character> set = new HashSet<>();
		for(int right=0; right<s.length(); right++) {
			while(set.contains(s.charAt(right))) {
				set.remove(s.charAt(left));
				left++;
			}
			set.add(s.charAt(right));
			len = Math.max(len, right-left+1);
		}
		
		return len;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s = "pwwkew";
		System.out.println(lengthOfLongestSubstring(s));
	}

}
