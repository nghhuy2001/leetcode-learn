package top_150_interviews;

public class $80_Remove_Duplicates_from_Sorted_Array_II {

	public static int removeDuplicates(int[] nums) {
		
		// cách chuwea tối ưu
//		if (nums.length == 0) {
//			return -1;
//		}
//
//		int index = 1;
//		int limit = 2;
//
//		for (int i = 1; i < nums.length; i++) {
//			if (i == 1 && nums[i] == nums[i - 1]) {
//				limit = 0;
//				nums[index++] = nums[i];
//				continue;
//			}
//			if (nums[i] == nums[i - 1] && limit != 0) {
//				nums[index++] = nums[i];
//				limit--;
//			}
//			if (nums[i] != nums[i - 1]) {
//				limit = 1;
//				nums[index++] = nums[i];
//			}
//		}
//		return index;
		
		if(nums.length == 0 ) return 0;
		int index = 2;
		for(int i=2; i<nums.length; i++) {
			if(nums[i] != nums[index-2]) {
				nums[index++] = nums[i];
			}
		}
		return index;
		
		
	}

	public static void main(String[] args) {
//		int[] nums = { 1, 1, 1, 2, 2, 3 };
		int[] nums = { 0, 0, 1, 1, 1, 1, 2, 3, 3 };
		System.out.println(removeDuplicates(nums));
	}

}
