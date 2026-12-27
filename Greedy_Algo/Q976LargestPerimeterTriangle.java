import java.util.*;
public class Q976LargestPerimeterTriangle {
    public static int largestTriangle(int[]nums){
        Arrays.sort(nums);
        for(int i=nums.length-1;i>=2;i--){
            if(nums[i-1]+nums[i-2]>nums[i]){
                return nums[i]+nums[i-1]+nums[i-2];
            }
        }
        return 0;
    }
    public static void main(String[] args) {
        int[]nums={2,1,2};
        System.out.println(largestTriangle(nums));
    }
    
}
