package top_150_interviews;

public class $8_String_to_Integer_atoi {
	public static int myAtoi(String s) {
		int index = 0, sign=1, result=0;
		int n = s.length();
		// tang index khi gapj " "
		while(index < n && s.charAt(index) == ' ') {
			index++;
		}
		
		// xu ly dau (-/+)
		if(index < n) {
			if(s.charAt(index) == '-') {
				sign = -1;
				index++;
			}
		}
		
		// dao nguoc
		while(index < n && Character.isDigit(s.charAt(index))) {
			int digit = s.charAt(index) - '0';
			
			if(result > (Integer.MAX_VALUE - digit)/10) {
				return sign==1 ? Integer.MAX_VALUE : Integer.MIN_VALUE;
			}
			result = result * 10 + digit;
			index++;
		}
		
		
		return result*sign;
	}

	public static void main(String[] args) {
		String s = "   42";
		System.out.println(myAtoi(s));

	}

}
