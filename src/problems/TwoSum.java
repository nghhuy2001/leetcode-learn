package problems;

import java.util.HashMap;
import java.util.Map;

public class TwoSum {

	public static void main(String[] args) {
		int[] nums = {3,4,5,6 };
		int target = 7;
		int[] result = twoSum(nums, target);
		
		System.out.println("[" + result[0] + ", " + result[1] + "]");
	}

	private static int[] twoSum(int[] nums, int target) {
		Map<Integer, Integer> map = new HashMap<>();
		for(int i=0; i<nums.length; i++) {
			int tmp = target - nums[i];
			if(map.containsKey(tmp)) {
				return new int[]{map.get(tmp), i};
			}
			map.put(nums[i], i);
		}
		return new int[]{-1, -1};
	}

}
