class Solution {
    public int longestConsecutive(int[] nums) {
        if(nums==null || nums.length==0){
            return 0;
        }
        HashSet<Integer> set=new HashSet<>();
        for(int num:nums){
            set.add(num);
        }
        int largestCount=0;
        int smallCount=Integer.MIN_VALUE;
        for(int num:set){
            if(!set.contains(num-1)){
                smallCount=1;
                int curr=num;
                while(set.contains(curr+1)){
                    smallCount++;
                    curr++;
                }
            }
            largestCount=Math.max(smallCount,largestCount);

        }
        return largestCount;
        
        
    }
}