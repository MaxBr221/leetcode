package Maxbr221.github.icompas.leet60;

import java.util.HashSet;

public class LongestConsecutiveSequence {

    public int longestConsecutive(int[] nums) {
        HashSet<Integer> conjuntos = new HashSet<>();
        for(int n: nums){
            conjuntos.add(n);
        }
        int maiorSequencia = 0;
        for(int num: conjuntos){
            int tamanhoSequencia = 1;
            if(!conjuntos.contains(num - 1)){
                int atual = num;
                while(conjuntos.contains(atual + 1)){
                    tamanhoSequencia ++;
                    atual ++;
                }
                if(maiorSequencia < tamanhoSequencia){
                    maiorSequencia = tamanhoSequencia;
                }
            }
        }
        return maiorSequencia;
    }
}
