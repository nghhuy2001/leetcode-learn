package On;

public class $169_Majority_Element {

	public static int majorityElement(int[] nums) {
		int candidate = 0;
		int vote = 0;
		for(int i = 0; i<nums.length; i++) {
			if(vote == 0) {
				vote += 1;
				candidate = nums[i];
				continue;
			}
			if(nums[i] == candidate) vote += 1;
			else vote -= 1;
		}
		return candidate;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int [] nums = {2,2,1,1,1,2,2};
		System.out.println(majorityElement(nums));
	}

}
