package top_150_interviews;

public class $122_Best_TimetoBuy_and_Sell_Stock_II {

	public static int maxProfit(int[] prices) {
		int minPrice = Integer.MAX_VALUE;
		int maxProfit = 0;

		for (int price : prices) {
			if (minPrice > price) {
				minPrice = price;
			} else {
				maxProfit += price - minPrice;
				minPrice = price;
			}
		}

		return maxProfit;

//		int maxProfit = 0;
//		for(int i=1; i<prices.length; i++) {
//			if(prices[i] > prices[i-1]) {
//				maxProfit += prices[i] - prices[i-1];
//			}
//		}
//		return maxProfit;

	}

	public static void main(String[] args) {
		int[] prices = { 7, 1, 5, 3, 6, 4 };
		System.out.println(maxProfit(prices));

	}

}
