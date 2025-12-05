package On;

import java.util.ArrayList;
import java.util.List;

public class $6ZigzagConversion {
	public static String convert(String s, int numRows) {
		// tao so hang
		StringBuilder[] sb = new StringBuilder[numRows];
		for(int i=0; i<numRows; i++) {
			sb[i] = new StringBuilder();
		}
		
		//bien dieu khien len (1) / xuong (-1)
		int direction = 1;
		int row = 0;
		
		//duyet s
		for(int i=0; i<s.length(); i++) {
			
			sb[row] = sb[row].append(s.charAt(i));
			
			if(row == 0) {
				direction = 1;
			}
			
			if(row == numRows-1) {
				direction = -1;
			}
			
			row += direction; // tang hoac giam row
		}
		StringBuilder result = new StringBuilder();
		for(StringBuilder item : sb) {
			result.append(item);
		}
		
		return result.toString();
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s = "PAYPALISHIRING";
		int numRows = 3;
		System.out.println(convert(s, numRows));
	}

}
