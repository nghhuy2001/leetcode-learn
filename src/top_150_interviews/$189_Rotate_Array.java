package top_150_interviews;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class $189_Rotate_Array {
	public static void rotate(int[] nums, int k) {
		int n = nums.length;
		k = k % n; 

		// vd 1,2,3,4,5,6,7
		// dao toan bo mang => 7,6,5,4,3,2,1
		reverse(nums, 0, n - 1);
		// dao k phan tu dau tien => 7,6,5,4,3,2,1 => 5,6,7,4,3,2,1
		reverse(nums, 0, k - 1);
		// dao phan tu con lai => 5,6,7,4,3,2,1 => 5,6,7,1,2,3,4
		reverse(nums, k, n - 1);
		
		System.out.println(Arrays.toString(nums));
	}

	public static void reverse(int[] nums, int left, int right) {
		while (left < right) {
			int temp = nums[left];
			nums[left] = nums[right];
			nums[right] = temp;
			left++;
			right--;
		}
	}

	public static void main(String[] args) {
		int[] nums = { -1, -100, 3, 99 };
		int k = 4;
		rotate(nums, k);

	}

}
