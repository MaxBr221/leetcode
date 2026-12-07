package Maxbr221.github.icompas.leet62;

public class MinimumSizeSubarraySum {

    public int minSubArrayLen(int target, int[] nums) {
        if (nums == null || nums.length == 0) {
            return 0;
        }
        int menorTamanho = Integer.MAX_VALUE;
        for(int i = 0; i < nums.length; i++){
            int contTamanho = 0;
            int somaAcumulada = 0;
            for(int j = i; j < nums.length; j++){
                somaAcumulada += nums[j];
                contTamanho++;
                if(somaAcumulada >= target){
                    if(contTamanho < menorTamanho){
                        menorTamanho = contTamanho;
                    }
                }
            }

        }if(menorTamanho == Integer.MAX_VALUE){
            return 0;
        }else{
            return menorTamanho;
        }
    }
}
