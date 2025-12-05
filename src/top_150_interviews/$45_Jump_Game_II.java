package top_150_interviews;

public class $45_Jump_Game_II {
	public static int jump(int[] nums) {
		int end = 0; // tầm nhảy hiện tại
		int step = 0; // so buoc da nhay
		int farthest = 0; // sô bước có thể nhảy xa nhất tại vị trí thứ i
		
		// khong xet vi tri cuoi cung
		for(int i=0; i<nums.length-1; i++) {
			farthest = Math.max(farthest, nums[i] + i);
			if(end == i) { // đi hết tầm nhảy hiện tại
				step ++;
				end = farthest;
			}
		}
		return step;
		
		
				
	}

	public static void main(String[] args) {
		int [] nums = {2,3,1,1,4};
		System.out.println(jump(nums));

	}

}
