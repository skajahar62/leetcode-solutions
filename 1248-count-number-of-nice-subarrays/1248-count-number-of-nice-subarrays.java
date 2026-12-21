class Solution {
    public int numberOfSubarrays(int[] nums, int k) {
      return atMost(nums,k)- atMost(nums,k-1);
    }
    private int atMost(int []nums,int k){
     int left=0;
     int count=0;
     int odd=0;
     for(int i=0;i<nums.length;i++){
        if(nums[i]%2 !=0){
            odd++;
        }
        while(odd>k){
            if(nums[left]%2!=0){
                odd--;
            }
            left++;
        }
        count +=i-left+1;
     }
     return count;

    }
}