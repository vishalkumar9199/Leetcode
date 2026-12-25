import java.util.Arrays;

public class Q452MinimumNumberofArrowtoBurstBalloons{
    public static int findMinArrowShots(int[][] points){
         Arrays.sort(points,(a,b)->(a[1]<=b[1]?-1:1));
         int countArrow=1;
         int lastEnd=points[0][1];

         for(int[]point:points){
            if(point[0]>lastEnd){
                countArrow++;
                lastEnd=point[1];
            }
         }
         return countArrow;
    } 
    public static void main(String[] args) {
        int[][]points = {{10,16},{2,8},{1,6},{7,12}};
        System.out.println(findMinArrowShots(points));
    }
}