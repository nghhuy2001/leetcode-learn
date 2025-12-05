package top_150_interviews;

import java.util.Arrays;

public class $88_Merger_Sorted_Array {

	public static void merge(int[] nums1, int m, int[] nums2, int n) {
		// Lưu vị trí cuối
		int d = m + n - 1;
		int m2 = m - 1;
		int n2 = n - 1;

		// Duyệt từ cuối phần tử cần gợp của mỗi mảng
		while(m2>=0 && n2>=0) {
			if (nums1[m2] <= nums2[n2]) {
				nums1[d--] = nums2[n2--];
			} else
				nums1[d--] = nums1[m2--];
		}
		
		// Nếu n2 vẫn còn phần tử thì ta cứ copy luôn vào vị trí d sau đó trừ d như thường
		while(n2 >= 0) {
			nums1[d--] = nums2[n2--];
		}
		
		System.out.println(Arrays.toString(nums1));
	}

	public static void main(String[] args) {
		int[] nums1 = { 0 };
		int[] nums2 = { 1 };
		int m = 0, n = 1;

		merge(nums1, m, nums2, n);
	}

}
