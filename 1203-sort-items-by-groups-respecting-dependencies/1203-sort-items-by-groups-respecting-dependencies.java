
import java.util.*;

class Solution {

    public int[] sortItems(int n, int m, int[] group,
                           List<List<Integer>> beforeItems) {

        // Step 1: Assign a unique group to ungrouped items
        for (int i = 0; i < n; i++) {
            if (group[i] == -1) {
                group[i] = m++;
            }
        }

        // Step 2: Create graphs
        List<List<Integer>> itemGraph = new ArrayList<>();
        List<List<Integer>> groupGraph = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            itemGraph.add(new ArrayList<>());
        }

        for (int i = 0; i < m; i++) {
            groupGraph.add(new ArrayList<>());
        }

        // Step 3: Create indegree arrays
        int[] itemIndegree = new int[n];
        int[] groupIndegree = new int[m];

        // Step 4: Build graphs
        for (int i = 0; i < n; i++) {

            for (int prev : beforeItems.get(i)) {

                // Item dependency
                itemGraph.get(prev).add(i);
                itemIndegree[i]++;

                // Group dependency
                if (group[prev] != group[i]) {

                    groupGraph.get(group[prev]).add(group[i]);

                    groupIndegree[group[i]]++;
                }
            }
        }

        // Step 5: Topological sort for groups
        List<Integer> groupOrder =
            topologicalSort(groupGraph, groupIndegree, m);

        if (groupOrder.size() != m) {
            return new int[0];
        }

        // Step 6: Topological sort for items
        List<Integer> itemOrder =
            topologicalSort(itemGraph, itemIndegree, n);

        if (itemOrder.size() != n) {
            return new int[0];
        }

        // Step 7: Group items according to group order
        List<List<Integer>> orderedItems = new ArrayList<>();

        for (int i = 0; i < m; i++) {
            orderedItems.add(new ArrayList<>());
        }

        for (int item : itemOrder) {
            orderedItems.get(group[item]).add(item);
        }

        // Step 8: Build final answer
        int[] result = new int[n];
        int index = 0;

        for (int g : groupOrder) {

            for (int item : orderedItems.get(g)) {
                result[index++] = item;
            }
        }

        return result;
    }

    // Kahn's Algorithm
    private List<Integer> topologicalSort(
        List<List<Integer>> graph,
        int[] indegree,
        int size) {

        Queue<Integer> queue = new LinkedList<>();

        for (int i = 0; i < size; i++) {
            if (indegree[i] == 0) {
                queue.offer(i);
            }
        }

        List<Integer> result = new ArrayList<>();

        while (!queue.isEmpty()) {

            int node = queue.poll();
            result.add(node);

            for (int neighbor : graph.get(node)) {

                indegree[neighbor]--;

                if (indegree[neighbor] == 0) {
                    queue.offer(neighbor);
                }
            }
        }

        return result;
    }
}
