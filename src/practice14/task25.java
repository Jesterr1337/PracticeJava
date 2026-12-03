import java.util.*;

public class task25 {
    public static void main(String[] args) throws Exception {
        int[] nums=new int[5000];for(int i=0;i<nums.length;i++)nums[i]=i;nums[4998]=123456;nums[4999]=654321;int target=777777;long ops=0;int[] naive={-1,-1};outer:for(int i=0;i<nums.length;i++)for(int j=i+1;j<nums.length;j++){ops++;if(nums[i]+nums[j]==target){naive=new int[]{i,j};break outer;}}long fastOps=0;Map<Integer,Integer> seen=new HashMap<>();int[] fast={-1,-1};for(int i=0;i<nums.length;i++){fastOps++;int need=target-nums[i];if(seen.containsKey(need)){fast=new int[]{seen.get(need),i};break;}seen.put(nums[i],i);}System.out.println("Naive ops="+ops+", fast ops="+fastOps+", pair="+Arrays.toString(fast));
    }

}
