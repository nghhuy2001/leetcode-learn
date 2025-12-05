package top_150_interviews;

public class $121_Best_TimetoBuy_and_Sell_Stock {

	public static int maxProfit(int[] prices) {
//		int minPrice = Integer.MAX_VALUE;
//		int maxProfit = 0;
//
//		for (int price : prices) {
//			if (price < minPrice) {
//				minPrice = price;
//				continue;
//			}
//			if (Math.max(maxProfit, price - minPrice) > maxProfit)
//				maxProfit = price - minPrice;
//		}
//		return maxProfit;

		/* Theo giải thuật Kadane’s Algorithm */
		int maxCurrent = 0;
		int maxSoFar = 0;
		for (int i = 1; i < prices.length; i++) {
			maxCurrent = Math.max(0, maxCurrent+ prices[i] - prices[i-1]);
			maxSoFar = Math.max(maxSoFar, maxCurrent);
		}
		return maxSoFar;
	}

	public static void main(String[] args) {
		 int [] prices = {7,1,5,3,6,4};
		//int[] prices = { 7, 6, 4, 3, 1 };
		System.out.println(maxProfit(prices));

	}

}
