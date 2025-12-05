package top_150_interviews;

public class test {
	public static void main(String[] args) {
		int [] nums = {3,2,1,0,4};
		
		int maxJump = nums[0];
		for(int i=0; i<nums.length; i++) {
			if(i> maxJump) System.out.println(false);;
			maxJump = Math.max(maxJump, nums[i] + i);
		}
		System.out.println(true);
	}
}
