package On;

public class $80RemoveDuplicatesfromSortedArray2 {

	public static int removeDuplicates(int[] nums) {
		int index = 2;
		for (int i = 2; i < nums.length; i++) {
			if(nums[i] == nums[index-2]) continue;
			nums[index++] = nums[i];
		}
		return index;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] nums = { 1,1,1,2,2,3};
		System.out.println(removeDuplicates(nums));
	}

}
