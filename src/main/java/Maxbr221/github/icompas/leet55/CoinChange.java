package Maxbr221.github.icompas.leet55;

import java.util.Arrays;

public class CoinChange {
    //Entrada:moedas = [2,2,5,2], quantidade = 6
    //moedas = [2,2,5,2], quantidade = 6
    // Saída: 3
    public int coinChange(int[] coins, int amount) {
        int[] dp = new int[amount + 1];
        Arrays.fill(dp, amount + 1);
        dp[0] = 0;
        for (int valorAtual = 1; valorAtual < amount + 1; valorAtual++) {
            for (int moeda: coins){
                if(moeda <= valorAtual){
                    if(dp[valorAtual - moeda] != amount + 1){
                        dp[valorAtual] = Math.min(dp[valorAtual], dp[valorAtual - moeda] + 1);

                    }
                }
            }
        }
        if(dp[amount] == amount + 1){
            return -1;
        }
        return dp[amount];
    }
}
