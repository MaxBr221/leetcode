package Maxbr221.github.icompas.leet56;

public class MaximumAverageSubarrayI {
    //Entrada:
    //int[] nums = new int[]{1, 12, -5, -6, 50, 3};
    //int k = 4;
    //Saída: 12,75000
    public double findMaxAverage(int[] nums, int k) {
        double somaAtual = 0;
        for(int i = 0; i < k; i++){
            somaAtual += nums[i];

        }
        double somaMaxima = somaAtual;
        for(int i = k; i < nums.length; i++){
            somaAtual += nums[i];
            somaAtual -= nums[i - k];
            if(somaAtual > somaMaxima){
                somaMaxima = somaAtual;
            }
        }
        double resultadoFinal = somaMaxima / k;
        return resultadoFinal;

    }
}
