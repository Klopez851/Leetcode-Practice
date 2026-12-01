package Search;

import java.util.*;

public class BreadthFirst {
    public static void breathFirst(List<List<Integer>> adjacencyList, int start, boolean[] visited){
        //make and initialize queque qith start
        //while there are items in q
        //pop item from queque
        //if its not visited
        //mark it as visited
        //append the neigbors that havent been visited to the the q
        Queue<Integer> queue = new LinkedList<>();
        queue.offer(start);

        while(queue.size()>0){
            int node = queue.poll();

            if(!visited[node]){
                visited[node] = true;
                System.out.println("visited "+ node);
                for(int neighbor : adjacencyList.get(node)){
                    if(!visited[neighbor]) {
                        queue.offer(neighbor);
                    }
                }
            }

        }


    }
    public static void main(String[] args) {
        List<List<Integer>> graph = new ArrayList<>();

        graph.add(Arrays.asList(1, 2));       // 0
        graph.add(Arrays.asList(0, 3, 4));    // 1
        graph.add(Arrays.asList(0, 5));       // 2
        graph.add(Arrays.asList(1, 6));       // 3
        graph.add(Arrays.asList(1, 7, 8));    // 4
        graph.add(Arrays.asList(2, 9));       // 5
        graph.add(Arrays.asList(3));          // 6
        graph.add(Arrays.asList(4));          // 7
        graph.add(Arrays.asList(4, 10));      // 8
        graph.add(Arrays.asList(5, 11));      // 9
        graph.add(Arrays.asList(8));          // 10
        graph.add(Arrays.asList(9));          // 11
        //answer will be in ascending order
        boolean[] visited = new boolean[graph.size()];
        breathFirst(graph,0,visited);

    }

}
