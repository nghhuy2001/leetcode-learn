package On;

public class $12IntegertoRoman {
	public static String intToRoman(int num) {
		String[] keys = { "M", "CM", "D", "CD", "C", "XC", "L", "XL", "X", "IX", "V", "IV", "I" };
		int[] values = { 1000, 900, 500, 400, 100, 90, 50, 40, 10, 9, 5, 4, 1 };
		StringBuilder sb = new StringBuilder();
		while (num > 0) {
			for (int i = 0; i < keys.length; i++) {
				if (num >= values[i]) {
					sb.append(keys[i]);
					num = num - values[i];
					break;
				}
			}
		}
		return sb.toString();
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int num = 1994;
		System.out.println(intToRoman(num));
	}

}
