class Solution {
    public List<Integer> majorityElement(int[] nums) {
        ArrayList<Integer> result=new ArrayList<>();
        int candidate1=0;
        int candidate2=0;
        int count1=0;
        int count2=0;
        for(int i=0;i<nums.length;i++){
            if(candidate1==nums[i]){
                count1++;
            }else if(candidate2==nums[i]){
                count2++;
            }
            else if(count1==0){
                candidate1=nums[i];
                count1=1;
            }else if(count2==0){
                candidate2=nums[i];
                count2=1;
            }else{
                count1--;
                count2--;
            }
        }
        int actualCount1=0;
        int actualCount2=0;
        for(int i=0;i<nums.length;i++){
            if(candidate1==nums[i]){
                actualCount1++;
            }
            else if(candidate2==nums[i]){
                actualCount2++;
            }
        }
        int con=nums.length/3;
        if(actualCount1>con){
            result.add(candidate1);
        }
        if(actualCount2>con){
            result.add(candidate2);
        }
        return result;
    }
} 