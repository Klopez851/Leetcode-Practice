package LeetcodeProblems.ArraysAndHashing;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class FindAllNumbersDisappearedInAnArray448 {
    public static List<Integer> findDisappearedNumbers(int[] nums) {
//        List<Integer> result = new ArrayList<>();
//        HashSet<Integer> rangeOfPossibleValues = new HashSet<>(
//                IntStream.range(1, nums.length)
//                        .boxed()
//                        .collect(Collectors.toSet())
//        );
//
//        for(int num: nums){
//            rangeOfPossibleValues.remove(num);
//        }
//
//       for(int num: rangeOfPossibleValues){
//           result.add(num);
//       }
//
//       return result;

//        List<Integer> result = new ArrayList<>();
//        HashSet<Integer> rangeOfPossibleValues = new HashSet<>();
//
//        for(int num: nums){
//            rangeOfPossibleValues.add(num);
//        }
//
//        for (int i = 1; i <= nums.length ; i++) {
//            if(!rangeOfPossibleValues.contains(i)){
//                result.add(i);
//            }
//        }
//
//        return result;

        return new ArrayList<>();
    }

    public static void main(String[] args) {
        int[] nums = {4,3,2,7,8,2,3,1};
        System.out.println(findDisappearedNumbers(nums));
    }
}
