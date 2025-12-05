package top_150_interviews;

import java.util.HashMap;
import java.util.Map;

public class $169_Majority_Element {
	public static int majorityElement(int[] nums) {
		if(nums.length == 0) return 0;
		
		int dedicate = 0;
		int vote = 0;
		
		for(int num : nums) {
			if(vote == 0) {
				dedicate = num;
				vote++;
			}else if(num == dedicate) {
				vote++;
			}else vote --;
		}
		return dedicate;
	}

	public static void main(String[] args) {
		int nums[] = {2,2,1,1,1,2,2};
		System.out.println(majorityElement(nums));
	}

}
