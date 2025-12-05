package test;

import java.util.Scanner;

public class test1 {

	public static int test (int n) {
		int result = 0;
		int left =0, right = n/2;
		
		if(n < 2) return n;
		
		while(left <= right) {
			int mid = left + (right-left)/2;
			
			if(mid <= n/mid) {
				result = mid;
				left = mid + 1;;
			}else {
				right = mid -1;
			}
		}
		
		return result;
	}
	
	public static void main(String[] args) {
		System.out.println(test(4));

	}

}
