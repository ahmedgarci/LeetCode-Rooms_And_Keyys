class Solution {
    public boolean canVisitAllRooms(List<List<Integer>> rooms) {
        boolean[] visited = new boolean[rooms.size()];
        visited[0]=true;
        DFS(rooms.get(0),rooms,visited);
        for(int i=0; i< rooms.size();i++){
            if(!visited[i]) return false;
        }
        return true;
    }

    public void DFS(List<Integer> current_room,List<List<Integer>> rooms,boolean[] visited){
        for(Integer node : current_room){
            if(!visited[node]){
                visited[node] = true;
                DFS(rooms.get(node),rooms,visited);
            }
        }
    }

}