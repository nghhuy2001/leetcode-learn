package On;

import java.util.Arrays;

public class $189RotateArray {
	public static void move(int [] nums, int left, int right) {
		while(left < right) {
			int temp = nums[left];
			nums[left] = nums[right];
			nums[right] = temp;
			left++;
			right--;
		}
		
	}
	public static void rotate(int[] nums, int k) {
		int n = nums.length;
		k = k % n;
		move(nums, 0, n-1);
		move(nums, 0, k-1);
		move(nums, k, n-1);
		
		System.out.println(Arrays.toString(nums));
		
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int [] nums = {1,2,3,4,5,6,7};
		int k =3;
		rotate(nums, k);
	}

}
