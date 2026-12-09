public class Main {
    public static void main(String[] args) {
        int[] prices = {7, 2, 5, 1, 8, 3, 9};

        int minimumPrice = prices[0];
        int maxProfit = Integer.MIN_VALUE;
        int buyPrice = prices[0];
        int sellPrice = prices[1];

        // One traversal: track the lowest earlier price
        for (int i = 1; i < prices.length; i++) {
            int profit = prices[i] - minimumPrice;

            if (profit > maxProfit) {
                maxProfit = profit;
                buyPrice = minimumPrice;
                sellPrice = prices[i];
            }

            if (prices[i] < minimumPrice) {
                minimumPrice = prices[i];
            }
        }

        System.out.println("Maximum Profit: " + maxProfit);
        System.out.println("Buy Price: " + buyPrice);
        System.out.println("Sell Price: " + sellPrice);
    }
}
