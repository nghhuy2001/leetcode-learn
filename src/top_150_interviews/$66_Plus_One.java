package top_150_interviews;

import java.util.Arrays;

public class $66_Plus_One {
	public static int[] plusOne(int[] digits) {
		int carry  = 0;
		for(int i=digits.length-1; i>=0; i--) {
			digits[i]++;
			if(digits[i] < 10) {
				return digits;
			}
			digits[i] = 0;
		}
		
		int [] result = new int[digits.length+1];
		result[0] = 1;
		
		return result;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] digits = { 9,9,9,9,9,9 };
//		int [] digits = {1,2,3};
		System.out.println(Arrays.toString(plusOne(digits)));
	}

}
