// package Greedy_Algo;
import java.util.*;

public class Q455AssignCookies{
      public static int findContentChildren(int[]child, int[]cookies) {
        Arrays.sort(child);
        Arrays.sort(cookies);

        int i=0,j=0;
        int m=child.length;
        int n=cookies.length;

        while(i<m && j<n){
            if(cookies[j]>=child[i]){
                i++;
            }else{
                j++;
            }
        }
        return i;
      }
    public static void main(String[] args) {
        int[]g = {1,2,3};
        int[]s = {1,1};

        System.out.println(findContentChildren(g, s));
        
    }

}
