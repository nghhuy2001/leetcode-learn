package top_150_interviews;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class $15_3Sum {
	public static List<List<Integer>> threeSum(int[] nums) {
		Arrays.sort(nums);
		List<List<Integer>> res = new ArrayList<List<Integer>>();
		for (int i = 0; i < nums.length - 2; i++) {
			int left = i + 1;
			int right = nums.length - 1;
			int target = -nums[i];
			if (i > 0 && nums[i] == nums[i - 1])
				continue;
			while (left < right) {
				int sum = nums[left] + nums[right];

				if (sum < target)
					left++;
				else if (sum > target)
					right--;
				else {
					res.add(Arrays.asList(nums[i], nums[left], nums[right]));
					while (left < right && nums[left] == nums[left + 1])
						left++;
					while (left < right && nums[right] == nums[right - 1])
						right--;
					left++;
					right--;
				}
			}
		}
		return res;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] nums = { -1, 0, 1, 2, -1, -4 };
		List<List<Integer>> list = threeSum(nums);
		for (List<Integer> item : list) {
			System.out.println(item);
		}
	}

}
