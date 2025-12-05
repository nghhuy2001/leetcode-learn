package On;

public class $27_Remove_Element {

	public static int removeElement(int[] nums, int val) {
		int index = 0;
		for(int i=0; i<nums.length; i++) {
			if(nums[i]==val) continue;
			nums[index++] = nums[i];
		}
		
		return index;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int [] nums = {3,2,2,3};
		int val = 3;
		System.out.println(removeElement(nums, val));
	}

}
