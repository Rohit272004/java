
public class BuySellStock {

    public static void main(String[] args) {
        int prize[] = {7, 4, 5, 3, 6, 1};
        // int prize[] = {7, 6, 4, 3, 1};
        int maxProfit = buySellStock(prize);
        System.out.println(maxProfit);
        System.out.println("");
    }

    public static int buySellStock(int prize[]) {
        int buyPrize = Integer.MAX_VALUE;
        int maxProfit = 0;
        int costPrize = 0, sellPrize = 0;

        for (int i = 0; i < prize.length; i++) {
            if (buyPrize < prize[i]) {
                //profit condition
                int profit = prize[i] - buyPrize;
                maxProfit = Math.max(maxProfit, profit);
                costPrize = buyPrize;
                sellPrize = prize[i];

            } else {
                buyPrize = prize[i];
            }
        }
        System.out.println("Cost prize is " + costPrize + " and Selling price is " + sellPrize);
        return maxProfit;
    }
}
