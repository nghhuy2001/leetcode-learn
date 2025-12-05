package top_150_interviews;

public class $6_Zigzag_Conversion {

	public static String convert(String s, int numRows) {
		if(numRows == 1) return s;
		StringBuilder[] sb = new StringBuilder[numRows];
		for (int i = 0; i < numRows; i++) {
			sb[i] = new StringBuilder();
		}
		
		int row = 0;
		int flag = 1; // 1 xuong, -1 len
		for (int i = 0; i < s.length(); i++) {
			sb[row].append(s.charAt(i));
			
			if(row == 0) {
				flag = 1;
			}
			
			if(row == numRows-1) {
				flag = -1;
			}
			row += flag;
		}
		StringBuilder result = new StringBuilder();
		for (StringBuilder sbItem : sb) {
			result.append(sbItem);
		}
		return result.toString();
	}

	public static void main(String[] args) {
		String s = "AB";
		int numRows = 1;

		System.out.println(convert(s, numRows));

	}

}
