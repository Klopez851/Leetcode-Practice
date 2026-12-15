package LeetcodeProblems.ArraysAndHashing;

import java.util.Arrays;
import java.util.HashMap;

public class TwoSum1 {
    public static int[] twoSum(int[] nums, int target) {
        HashMap<Integer, Integer> seenNumbers = new HashMap<>();
        int firstIndex = 0;
        int secondIndex=0;

        for (int i = 0; i < nums.length ; i++) {
            int difference = target - nums[i];
            if(seenNumbers.containsKey(difference)){
                firstIndex = i;
                secondIndex = seenNumbers.get(difference);
                break;
            }
            seenNumbers.put(nums[i], i);
        }

       return new int[]{firstIndex,secondIndex};
    }

    public static void main(String[] args) {
        int[] nums = {2,11,15,7};
        int target = 9;
        System.out.println(Arrays.toString(twoSum(nums, target)));

    }
}
