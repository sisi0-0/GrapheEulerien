package model;

import java.util.Arrays;

public class Dijkstra {
    private int[][] graph;
    private int[] dist;//pour enregistrer les distances , puis la plus courte est à l'inidice de end 
    private boolean[] visited;//
    private int start, end;//les id de sommet de depart et arrivé
    
    public Dijkstra(int[][] graph, int start, int end) {
        this.graph = graph;
        this.start = start;
        this.end = end;
        int size = graph.length;
        dist = new int[size];
        visited = new boolean[size];
        Arrays.fill(dist, Integer.MAX_VALUE);//l'infini
        dist[start] = 0;
    }
    
    public void dijkstra() {
        for (int i = 0; i < graph.length; i++) {
            int curr = getMinVertex();
            visited[curr] = true;
            for (int j = 0; j < graph.length; j++) {
                int weight = graph[curr][j];
                if (weight > 0 && !visited[j]) {
                    int newDist = dist[curr] + weight;
                    if (newDist < dist[j]) {
                        dist[j] = newDist;
                    }
                }
            }
        }
    }
    
    private int getMinVertex() {
        int minVertex = -1;
        for (int i = 0; i < dist.length; i++) {
            if (!visited[i] && (minVertex == -1 || dist[i] < dist[minVertex])) {
                minVertex = i;
            }
        }
        return minVertex;
    }
    
    public int getShortestDistance() {
        return dist[end];
    }


    //le testtttt 
/*   public static void main(String[] args) {

//un graph aléatoire 

        //    	int size = 5;
//      int[][] graph = new int[size][size];
//      Random random = new Random();
//      for (int i = 0; i < size; i++) {
//          for (int j = 0; j < size; j++) {
//              if (i == j) {
//                 graph[i][j] = 0;
//              } else {
//                 int weight = random.nextInt(10) + 1; // Random weight between 1 and 10
//                 graph[i][j] = weight;
//                 graph[j][i] = weight; // Graph is undirected
//              }
//          }
//      }
//    for (int i = 0; i < size; i++) {
//      for (int j = 0; j < size; j++) {
//          System.out.print(graph[i][j] + " ");
//      }
//    System.out.println();
//    }
           

//un graph non-aléatoire
                
    int[][] graph = new int[][] {{0, 2, 0, 6, 0},{2, 0, 3, 8, 5},{0, 3, 0, 0, 7},{6, 8, 0, 0, 9},{0, 5, 7, 9, 0}};
    int start = 0;
    int end = 4;
    Dijkstra dijkstra = new Dijkstra(graph, start, end);
    dijkstra.dijkstra();
    System.out.println("Le chemin le plus court de " + start + " à " + end + " : " + dijkstra.getShortestDistance());
            }
 */ 
}