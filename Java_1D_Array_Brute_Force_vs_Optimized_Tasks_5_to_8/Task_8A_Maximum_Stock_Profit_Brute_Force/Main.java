public class Main {
    public static void main(String[] args) {
        int[] prices = {7, 2, 5, 1, 8, 3, 9};

        int maxProfit = Integer.MIN_VALUE;
        int buyPrice = 0;
        int sellPrice = 0;

        // Try every buying day and every later selling day
        for (int i = 0; i < prices.length - 1; i++) {
            for (int j = i + 1; j < prices.length; j++) {
                int profit = prices[j] - prices[i];

                if (profit > maxProfit) {
                    maxProfit = profit;
                    buyPrice = prices[i];
                    sellPrice = prices[j];
                }
            }
        }

        System.out.println("Maximum Profit: " + maxProfit);
        System.out.println("Buy Price: " + buyPrice);
        System.out.println("Sell Price: " + sellPrice);
    }
}
