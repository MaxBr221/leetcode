package Maxbr221.github.icompas.leet59;

import java.util.Arrays;

public class SquaresOfASortedArray {

    public int[] sortedSquares(int[] nums) {
        int[] newNums = new int[nums.length];

        for(int i = 0; i < nums.length; i++){
            newNums[i] = nums[i] * nums[i];
        }
        Arrays.sort(newNums);

        return newNums;
    }
}
