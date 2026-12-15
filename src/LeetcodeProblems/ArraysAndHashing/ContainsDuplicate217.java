package LeetcodeProblems.ArraysAndHashing;

import java.util.HashSet;

public class ContainsDuplicate217 {
    public static boolean containsDuplicate(int[] nums) {
        HashSet<Integer> hash = new HashSet<>();

        for (int i = 0; i <nums.length ; i++) {
            if(hash.contains(nums[i])){
                return true;
            }
            hash.add(nums[i]);
        }

        return false;
    }

    public static void main(String[] args) {
        int[] nums = {1,2,3,1};
        System.out.println(containsDuplicate(nums));
    }
}
