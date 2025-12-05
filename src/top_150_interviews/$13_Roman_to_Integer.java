package top_150_interviews;

import java.util.HashMap;
import java.util.Map;

public class $13_Roman_to_Integer {

	public static int romanToInt(String s) {
//*Cách 1: dùng Map => nhưng không hiệu quả 
//		Map<Character, Integer> map = new HashMap<>();
//		map.put('I', 1);
//		map.put('V', 5);
//		map.put('X', 10);
//		map.put('L', 50);
//		map.put('C', 100);
//		map.put('D', 500);
//		map.put('M', 1000);
//
//		char[] charArr = s.toCharArray();
//		int sum = 0;
//		for (int i = 0; i < charArr.length; i++) {
//			int curr = map.get(charArr[i]);
//			int next = (i + 1) == charArr.length ? map.get(charArr[charArr.length - 1]) : map.get(charArr[i + 1]);
//			if (curr < next)
//				sum = sum - curr;
//			else
//				sum = sum + curr;
//		}
//		return sum;

/* Cách 2:
 * Dùng mảng và phần tử để lưu giá trị prev và value Duyệt từ cuối về đầu nhé,
 * khỏi cần xét vị trí kế tiếp
 */
		int sum = 0;
		char[] charArr = s.toCharArray();
		int prev = 0;
		for (int i = charArr.length - 1; i >= 0; i--) {
			int value = getValue(charArr[i]);
			if (prev == 0) {
				sum += value;
				prev = value;
				continue;
			}
			if (value < prev)
				sum -= value;
			else
				sum += value;

			prev = value;
		}
		return sum;
	}

	public static int getValue(char c) {
		switch (c) {
		case 'I':
			return 1;
		case 'V':
			return 5;
		case 'X':
			return 10;
		case 'L':
			return 50;
		case 'C':
			return 100;
		case 'D':
			return 500;
		case 'M':
			return 1000;
		}
		return 0;
	}

	public static void main(String[] args) {
		String s = "MCMXCIV";
		System.out.println(romanToInt(s));

	}

}
