package top_150_interviews;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class $167_Two_Sum_II {

	public static int[] twoSum(int[] numbers, int target) {
		int left = 0, right = numbers.length - 1;
		while (left < right) {
			int sum = numbers[left] + numbers[right];
			if (sum == target)
				return new int[] { left + 1, right + 1 };
			if (sum < target)
				left++;
			if (sum > target)
				right--;
		}
		return new int[] { -1, -1 };
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] numbers = { 2, 7, 11, 15 };
		int target = 9;
		System.out.println(Arrays.toString(twoSum(numbers, target)));
	}

}
