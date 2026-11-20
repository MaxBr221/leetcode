package Maxbr221.github.icompas.leet54;

public class HouseRobber {
    //Entrada: nums = [1,2,3,1]
    // Saída: 4
    // Explicação: Roube a casa 1 (dinheiro = 1) e depois roube a casa 3 (dinheiro = 3).
    //Valor total que você pode roubar = 1 + 3 = 4.
    public int rob(int[] nums) {
        if(nums.length == 1){
            return nums[0];
        }
        int[] dp = new int[nums.length];
        dp[0] = nums[0];
        dp[1] = Math.max(nums[0], nums[1]);
        for(int i = 2 ;i < nums.length; i++){
            // nums = [1,2,3,1]
            //dp[i] casa atual
            //dp[i - 1] casa anterior a i = 3 vai ser (2)
            //nums[i] é o valor atual da casa atual que é 3
            //dp[i - 2] vai pro indice 0 que o valor é 1
            //então qual o maior valor nesse ex: 2 ou 3 + 1
            dp[i] = Math.max(dp[i - 1], nums[i] + dp[i - 2]);
        }
        return dp[nums.length - 1];
    }
}
