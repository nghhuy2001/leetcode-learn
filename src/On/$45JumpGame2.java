package On;

public class $45JumpGame2 {
	public static int jump(int[] nums) {
		int step = 0;
		int end = 0;
		int farthest = 0;
		
		for(int i=0; i<nums.length-1; i++) {
			farthest = Math.max(farthest, nums[i] + i);
			if(end == i) {
				step ++;
				end = farthest;
			}
		}
		return step;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int nums[] = { 2, 3, 1, 1, 4 };
		System.out.println(jump(nums));
	}

}
