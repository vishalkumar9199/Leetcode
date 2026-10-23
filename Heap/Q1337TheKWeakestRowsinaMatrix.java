import java.util.*;

public class  Q1337TheKWeakestRowsinaMatrix{
     public static int[] kWeakestRows(int[][] mat, int k){
        int count=0;
        int[]res=new int[mat.length];
        for(int i=0;i<mat.length;i++){
            for(int j=0;j<mat[0].length;j++){
                if(mat[i][j]==1){
                    count++;
                    res[i]=count;
                }
            }
            count=0;
        }
         PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> {
                if (a[0] != b[0]) {
                    return Integer.compare(a[0], b[0]);
                }
                return Integer.compare(a[1], b[1]);
            }
        );

        for (int i = 0; i < res.length; i++) {
        pq.offer(new int[]{res[i], i});
        }
          int[] indexes = new int[k];

        // Extract 3 smallest numbers
        for (int i = 0; i < k; i++) {
            int[]pairs= pq.poll();
            indexes[i]=pairs[1];
           
        }
        return indexes;

     }
    public static void main(String[] args) {
        int[][]mat = {{1,1,0,0,0},{1,1,1,1,0},{1,0,0,0,0},{1,1,0,0,0},{1,1,1,1,1}}; 
        int k = 3;

        System.out.println(Arrays.toString(kWeakestRows(mat, k)));
    }
}