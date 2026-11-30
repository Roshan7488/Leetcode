class Solution {
    public void sortColors(int[] nums) {
        int zero=0;
        int ones=0;
        for(int i=0;i<nums.length;i++ ){
            if(nums[i]==0){
                zero+=1;
            }
            if(nums[i]==1){
                ones+=1;
            }
        }
        ones=zero+ones;
        for(int i=0;i<nums.length;i++){
            if(i<zero){
                nums[i]=0;
            }else if(i<ones){
                nums[i]=1;
            }else{
                nums[i]=2;
            }
        }
    }
}