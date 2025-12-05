package On;

public class $26RemoveDuplicatesfromSortedArray {

	public static int removeDuplicates(int[] nums) {
		int index = 1;
		for (int i = 1; i < nums.length; i++) {
			if(nums[i] == nums[i-1]) continue;
			nums[index++] = nums[i];
		}
		return index;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] nums = { 0,0,1,1,1,2,2,3,3,4};
		System.out.println(removeDuplicates(nums));
	}

}
