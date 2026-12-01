class Solution {
    public int majorityElement(int[] nums) {
        HashMap<Integer,Integer> map=new HashMap<>();
        int maxRepeat=1;
        int result=nums[0];
        for(int i=0;i<nums.length;i++){
            if(!map.containsKey(nums[i])){
                map.put(nums[i],1);
            }else{
                int temp=map.get(nums[i])+1;
                if(maxRepeat<temp){
                    maxRepeat=temp;
                    result=nums[i];
                }
                map.put(nums[i],temp);
            }
        }
        return result;
    }
}