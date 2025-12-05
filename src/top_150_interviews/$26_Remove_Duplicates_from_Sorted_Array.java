package top_150_interviews;

import java.util.Arrays;

public class $26_Remove_Duplicates_from_Sorted_Array {

	public static int removeDuplicates(int[] nums) {
		int index = 1;
//		for (int i = 0; i < nums.length; i++) {
//			if (nums[i] != nums[i + 1])
//				nums[index++] = nums[i];
//		}
		int prev = nums[0];
		for(int number : nums) {
			if(number != prev) {
				prev = number;
				nums[index++] = number;
			}
		}
		System.out.println(Arrays.toString(nums));
		return index;
	}

	public static void main(String[] args) {
		int[] nums = { 0,0,1,1,1,2,2,3,3,4 };
		System.out.println(removeDuplicates(nums));

	}

}
