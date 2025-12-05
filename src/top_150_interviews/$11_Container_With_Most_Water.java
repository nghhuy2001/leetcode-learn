package top_150_interviews;

public class $11_Container_With_Most_Water {
	public static int maxArea(int[] height) {
		int max = 0;
		int left = 0, right = height.length - 1;
		while (left < right) {
			int minHeight = Math.min(height[left], height[right]);
			int x = right - left;
			
			max = Math.max(max, minHeight * x);

			if (height[left] < height[right]) {
				left++; // cot ben trai nho hon
			} else
				right--; // cot ben phai nho hon
		}
		return max;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] height = { 1, 8, 6, 2, 5, 4, 8, 3, 7 };
		System.out.println(maxArea(height));
	}

}
