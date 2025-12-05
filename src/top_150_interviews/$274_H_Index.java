 package top_150_interviews;

import java.util.Arrays;

public class $274_H_Index {

	/*
	 * Thật ra là tìm số h nhỏ nhất chạy từ 1-h 
	 * VD 6,5,3,1,0 h = 0 
	 * bắt đầu từ 1 
	 * 1 nums[0]=6 > h => h = 1 
	 * 2 nums[1]=5 > h => h = 2 
	 * 3 nums[2]=3 > h => h = 3 
	 * 4 nums[3]=1 < h => return h = 3
	 * 
	 */
	public static int hIndex(int[] citations) {
		Arrays.sort(citations);
		int h = 0;
		for (int i = 0; i < citations.length; i++) {
			int paperCount = citations.length - i;
			if (citations[i] >= paperCount) {
				h = paperCount;
				break;
			}
		}
		return h;
	}

	public static void main(String[] args) {
		int[] num = { 3, 0, 6, 1, 5 };
		System.out.println(hIndex(num));

	}

}
