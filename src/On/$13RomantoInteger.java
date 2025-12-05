package On;

import java.util.HashMap;
import java.util.Map;

public class $13RomantoInteger {
	public static int romanToInt(String s) {
		Map<Character, Integer> map = new HashMap<>();
		map.put('I', 1);
		map.put('V', 5);
		map.put('X', 10);
		map.put('L', 50);
		map.put('C', 100);
		map.put('D', 500);
		map.put('M', 1000);

		char[] charArr = s.toCharArray();
		int sum = 0;
		int prev = 0;
		for (int i = charArr.length - 1; i >= 0; i--) {
			int curr = map.get(charArr[i]);
			if(prev == 0) {
				sum += curr;
				prev = curr;
				continue;
			}
			if(curr < prev) 
				sum -= curr;
			else sum += curr;
			
			prev = curr;
		}
		return sum;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s = "LVIII";
		System.out.println(romanToInt(s));
	}

}
