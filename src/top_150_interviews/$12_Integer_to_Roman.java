package top_150_interviews;

public class $12_Integer_to_Roman {
	public static String intToRoman(int num) {
		String[] c = { "M", "CM", "D", "CD", "C", "XC", "L", "XL", "X", "IX", "V", "IV", "I" };
		int[] n = { 1000, 900, 500, 400, 100, 90, 50, 40, 10, 9, 5, 4, 1 };
		
		StringBuilder s = new StringBuilder();
		while(num != 0) {
			for(int i=0; i<c.length; i++) {
				if(num >= n[i]) {
					s.append(c[i]);
					num -= n[i];
					break;
				}
			}
		}
		return s.toString();

	}

	public static void main(String[] args) {
		int num = 1994;
		System.out.println(intToRoman(num));

	}

}
