package LeetcodeProblems.TwoPointers;

import java.util.Stack;

public class BackspaceStringCompare844 {
    public static boolean backspaceCompare(String s, String t) {
        String[] listOfWords = new String[2];
        listOfWords[0] = s;
        listOfWords[1] = t;
        Stack<Character> stack = new Stack<>();

        int index = 0;
        for(String word: listOfWords) {
            for (int i = 0; i <word.length(); i++) {
                if(word.charAt(i)=='#'&& !stack.isEmpty() ){
                    stack.pop();
                    continue;
                } else if (word.charAt(i)!='#') {
                    stack.push(word.charAt(i));
                }
            }
            listOfWords[index] = stack.toString();
            stack.clear();
            index++;
        }

        if(listOfWords[0].equals(listOfWords[1])){
            return true;
        }
        return false;
    }

    public static void main(String[] args) {
        String s = "y#fo##f";
        String t = "y#f#o##f";
        System.out.println(backspaceCompare(s, t));
    }
}
