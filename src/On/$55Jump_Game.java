package On;

public class $55Jump_Game {
	public static boolean canJump(int[] nums) {
		int canJ = 0;
		for(int i=0; i<nums.length; i++) {
			if(canJ < i) return false;
			canJ = Math.max(canJ, nums[i] + i);
		}
		return true;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] nums = {3,2,1,0,4};
		System.out.println(canJump(nums));
	}

}
