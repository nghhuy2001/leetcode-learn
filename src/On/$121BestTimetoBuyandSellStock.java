package On;

public class $121BestTimetoBuyandSellStock {

	public static int maxProfit(int[] prices) {
		int maxCurrent = 0;
		int maxSoFar = 0;
		for(int i=1; i<prices.length; i++) {
			maxCurrent = Math.max(0,  maxCurrent + prices[i] - prices[i-1]);
			maxSoFar = Math.max(maxSoFar, maxCurrent);
		}
		return maxSoFar;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int [] prices = {7,1,5,3,6,4};
		System.out.println(maxProfit(prices));
	}

}
