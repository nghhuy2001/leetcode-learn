package On;

public class $122BestTimetoBuyandSellStock2 {

	public static int maxProfit(int[] prices) {
//		int maxProfix = Integer.MIN_VALUE;
//		int buy = prices[0];
//
//		for (int i = 1; i < prices.length; i++) {
//			if(buy > prices[i]) {
//				buy = prices[i];
//				continue;
//			}
//			int currentValue = prices[i] - buy;
//			maxProfix = Math.max(currentValue, maxProfix);
//		}
//		return maxProfix;
		
		int maxCurrent = 0;
		int maxSoFar = 0;
		for(int i=1; i<prices.length; i++) {
			maxCurrent = Math.max(0,  prices[i] - prices[i-1]);
			maxSoFar += maxCurrent;
		}
		return maxSoFar;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int [] prices = {7,1,5,3,6,4};
		System.out.println(maxProfit(prices));
	}

}
