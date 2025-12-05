package top_150_interviews;

import java.util.Arrays;

public class $_3Sum_Smaller {
	public static int threeSumSmaller(int[] nums, int target) {
		int count = 0;
		Arrays.sort(nums);
		for (int i = 0; i < nums.length - 2; i++) {
			int left = i + 1;
			int right = nums.length - 1;

			while (left < right) {
				int sum = nums[i] + nums[left] + nums[right];
				if (sum < target) {
					count += right - left;
					left++;
				}
				if (sum >= target)
					right--;
			}
		}

		return count;
	}

	public static void main(String[] args) {
		int[] nums = { -2, 0, 1, 3 };
		int target = 2;
		System.out.println(threeSumSmaller(nums, target));
	}

}
