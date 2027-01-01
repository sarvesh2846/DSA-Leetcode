import java.util.*;

class Solution {

    static class Edge{
        int src;
        int dest;
        public Edge(int src, int dest){
            this.src = src;
            this.dest = dest;
        }
    }

    public static boolean isBipartiteUtil(ArrayList<Edge> graph[]){
        Queue<Integer> q = new LinkedList<Integer>();
        int[] color = new int[graph.length];
        
        for(int i = 0; i < color.length; i++){
            color[i] = -1;
        }

        // Cover All Components
        for(int i = 0; i < graph.length; i++){
            if(color[i] == -1){
                
                //starting
                q.add(i);
                color[i] = 0;

                while(!q.isEmpty()){
                    int curr = q.remove();
                    
                    //conditions for Edges for curr Node
                    for(int j = 0; j < graph[curr].size(); j++){
                        Edge e = graph[curr].get(j);

                        //case 3
                        if(color[e.dest] == -1){
                            int nextCol = color[curr] == 0 ? 1 : 0;
                            color[e.dest] = nextCol;
                            q.add(e.dest);
                        }
                        //case 1
                        else if(color[e.dest] == color[curr]){
                            return false;
                        }

                        //case 2 -> do nothing
                    }
                }

            }
        }
        return true;
    }


    public boolean isBipartite(int[][] graphArr) {
        ArrayList<Edge> graph[] = new ArrayList[graphArr.length];

        for(int i = 0; i < graph.length; i++){
            graph[i] = new ArrayList<Edge>();
        }

        for(int i = 0; i < graphArr.length; i++){
            for(int j = 0; j < graphArr[i].length; j++){
                graph[i].add(new Edge(i, graphArr[i][j]));
            }
        }

        return isBipartiteUtil(graph);
    }
}