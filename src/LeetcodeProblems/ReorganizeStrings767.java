package LeetcodeProblems;


import java.util.HashMap;
import java.util.Map;
import java.util.PriorityQueue;

public class ReorganizeStrings767 {

    public static String reorganizeString(String s) {
        Map<Character, Integer> frequencyMap = new HashMap<>();

        for(int i = 0 ; i< s.length(); i++){
            frequencyMap.merge(s.charAt(i), 1, Integer::sum);
        }

        PriorityQueue<Character> maxHeap = new PriorityQueue<>((a,b) ->
                Integer.compare(frequencyMap.get(b),frequencyMap.get(a)));//The b before a is what makes it a max heap
        maxHeap.addAll(frequencyMap.keySet());

        StringBuilder stringBuilder = new StringBuilder();
        while(maxHeap.size()>=2){
            char char1 = maxHeap.poll();
            char char2 = maxHeap.poll();

            stringBuilder.append(char1);
            stringBuilder.append(char2);

            frequencyMap.put(char1, frequencyMap.get(char1)-1);
            frequencyMap.put(char2, frequencyMap.get(char2)-1);

            if(frequencyMap.get(char1)>0){
                maxHeap.offer(char1);
            }
            if(frequencyMap.get(char2)>0){
                maxHeap.offer(char2);
            }

        }

        if(!maxHeap.isEmpty()){
            char char1 = maxHeap.poll();
            if(frequencyMap.get(char1)>1){
                return "";
            }
            stringBuilder.append(char1);
        }

        return stringBuilder.toString();
    }

    public static void main(String[] args) {
        System.out.println(reorganizeString("aaab"));
    }
}
