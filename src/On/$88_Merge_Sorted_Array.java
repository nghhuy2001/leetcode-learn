package On;

import java.util.Arrays;

public class $88_Merge_Sorted_Array {

	public static void merge(int[] nums1, int m, int[] nums2, int n) {
		int m1 = m - 1;
		int n1 = n - 1;
		int d = m + n - 1;

		while (m1 >= 0 && n1 >= 0) {
			if (nums1[m1] < nums2[n1])
				nums1[d--] = nums2[n1--];
			else
				nums1[d--] = nums1[m1--];
		}
		while(n1>=0) {
			nums1[d--] = nums2[n1--];
		}
		System.out.println(Arrays.toString(nums1));
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] nums1 = { 0 };
		int[] nums2 = { 1};
		int m = 0, n = 1;
		merge(nums1, m, nums2, n);
	}

}
