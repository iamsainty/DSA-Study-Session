import java.util.ArrayList;
import java.util.List;

public class GraphRepresentation {
    public static void main(String[] args) {
        // A - C, D, E
        // B - C, F
        // C - A, B, E, F, G
        // D - A
        // E - A, C
        // F - B, C
        // G - C

        // 0 - 2, 3, 4
        // 1 - 2, 5
        // 2 - 0, 1, 4, 5, 6
        // 3 - 0
        // 4 - 0, 2
        // 5 - 1, 2
        // 6 - 2

        // graph store - 2 types 

        // matrix
        // adjacency list 

        int[][] graph = new int[7][7];

        int[][] edges = {
            {0,2}, {0,3}, {0,4},
            {1,2}, {1,5},
            {2,0}, {2,1}, {2,4}, {2,5}, {2,6},
            {3,0},
            {4,0}, {4,2},
            {5,1}, {5,2},
            {6,2}
        };

        for(int[] edge : edges){
            int src = edge[0];
            int dest = edge[1];

            graph[src][dest] = 1;
        }

        // Adjacency List

        // int[] arr = new int[5];

        // 0, 0, 0, 0, 0

        List<Integer>[] graphList = new ArrayList[7];

        for(int i = 0; i < 7; i++){
            graphList[i] = new ArrayList<>();
        }

        for(int[] edge : edges){
            int src = edge[0];
            int dest = edge[1];

            graphList[src].add(dest);
        }
    }
}
