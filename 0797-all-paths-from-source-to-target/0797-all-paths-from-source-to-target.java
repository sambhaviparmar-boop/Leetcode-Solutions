class Solution {

    public void DFS(int i ,int[][] graph, ArrayList<Integer> path, List<List<Integer>> ans, int des){

        if(i == des){
            ans.add(new ArrayList<>(path));
            return;
        }      

        for(int neighbour : graph[i]) {
             path.add(neighbour);

                DFS(neighbour, graph, path, ans, des);

                path.remove(path.size() - 1);
        }

     

    }



    public List<List<Integer>> allPathsSourceTarget(int[][] graph) {

      List<List<Integer>> ans = new ArrayList<>();
      ArrayList<Integer> path = new ArrayList<>();

        path.add(0);

      DFS(0 , graph , path, ans  , graph.length-1);

      return ans;

    }
}