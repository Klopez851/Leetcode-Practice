package LeetcodeProblems.TwoPointers;

import java.util.Arrays;

public class SquaresOfaSortedArray977 {
    public static int[] sortedSquares(int[] nums) {
        int[] result = new int[nums.length];
//
//        for (int i = 0; i < nums.length ; i++) {
//            result[i] = nums[i]*nums[i];
//        }
//        Arrays.sort(result);
//        return result;

        //Method using two pointer
        //start at the end of the list
        //initialize left and right pointers
        //iterathe through the list
        //if the right sr is greater add that to the result and move the riht and i left 1
        //compare again with the left pointer
        //if left pointer is bigger add that and move the index left 1 foward
        //while left<i

        int left = 0;
        int right = nums.length-1;
        int index = nums.length-1;

        while(left<=right){
            int leftSquare = nums[left]*nums[left];
            int rightSquare = nums[right]*nums[right];

            if(rightSquare>leftSquare){
                result[index] = rightSquare;
                right--;
            } else{
                result[index] = leftSquare;
                left++;
            }
            index--;
        }

        return result;

    }
    public static void main(String[] args) {
        int[] nums = {-7,-3,2,3,11};
        System.out.println(Arrays.toString(sortedSquares(nums)));
    }
}
