class Solution {

    void DFS(List<List<Integer>> rooms ,  boolean[] isvisited , int i , int[] count){

        isvisited[i] = true;
        count[0]++;

        for(int key : rooms.get(i)){

            if(!isvisited[key]){
                DFS(rooms, isvisited , key , count);
            }
        }
    }


    public boolean canVisitAllRooms(List<List<Integer>> rooms) {
        boolean[] isvisited = new boolean[rooms.size()];
        int count[] = {0};

        DFS(rooms, isvisited , 0 , count);

         return count[0] == rooms.size();
    }
}