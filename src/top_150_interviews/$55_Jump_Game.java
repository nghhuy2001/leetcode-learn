package top_150_interviews;

public class $55_Jump_Game {
	public static boolean canJump(int[] nums) {
		int maxJ = 0;
		for(int i=0; i<nums.length; i++) {
			
			// check khong du buoc nhay den cuoi 
			if(maxJ < i) return false; 
			
			// update so buoc co the nhay
			maxJ = Math.max(maxJ, nums[i] + i);
		}
		return true;
	}

	public static void main(String[] args) {
		int[] nums = { 3, 2, 1, 0, 4 };
		System.out.println(canJump(nums));
	}

}
