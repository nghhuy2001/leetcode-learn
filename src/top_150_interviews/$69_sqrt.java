package top_150_interviews;

public class $69_sqrt {
	public static int mySqrt(int x) {
		if (x < 2)
			return x;
		int left = 0, right = x / 2;
		int result = 0;

		while (left <= right) {
			int mid = left + (right - left) / 2;

			if (mid <= x / mid) { // mid * mid <= x tran so
				result = mid;
				left = mid + 1;
			} else
				right = mid - 1;
		}
		return result;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int x = 4;
		System.out.println(mySqrt(x));
	}

}
