package Maxbr221.github.icompas.leet63;

public class BestTimeToBuyAndSellStockII {

    public int maxProfit(int[] prices) {
        int lucroTotal = 0;
        for(int i = 0; i < prices.length - 1; i++){
            if(prices[i] < prices[i + 1]){
                lucroTotal += prices[i + 1] - prices[i];
            }
        }return lucroTotal;
    }
}
