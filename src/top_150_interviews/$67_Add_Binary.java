package top_150_interviews;

public class $67_Add_Binary {
	public static String addBinary(String a, String b) {
		StringBuilder sb = new StringBuilder();
		int carry = 0;
		int i = a.length() - 1, j = b.length() - 1;

		while (i >= 0 || j >= 0 || carry > 0) {
			int sum = carry;
			if (i >= 0)
				sum += a.charAt(i--) - '0';
			if (j >= 0)
				sum += b.charAt(j--) - '0';

			sb.append(sum % 2);
			carry = sum / 2;
		}
		return sb.reverse().toString();
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String a = "1010", b = "1011";
		System.out.println(addBinary(a, b));
	}

}
