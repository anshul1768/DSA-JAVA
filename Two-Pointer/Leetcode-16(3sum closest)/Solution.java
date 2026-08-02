class Solution {
    public int threeSumClosest(int[] nums, int target) {
        int n=nums.length;
        Arrays.sort(nums);
        int ans=800000;
        for(int i=0;i<n-2;i++){
            if(i>0 && nums[i]==nums[i-1]){
                continue;
            }
            int left=i+1;
            int right=n-1;

            int t=target-nums[i];

            while(left<right){
                int sum=nums[left]+nums[right];

                if(sum==t){
                    ans=nums[left]+nums[right]+nums[i];
                    return ans;
                }
                else if(sum<t){
                    int c_ans=nums[left]+nums[right]+nums[i];
                    if(Math.abs(target-ans)>Math.abs(target-c_ans)){
                        ans=c_ans;
                    }
                    left++;
                    while(left<n && nums[left]==nums[left-1]){
                        left++;
                    }
                }
                else{
                    int c_ans=nums[left]+nums[right]+nums[i];
                    if(Math.abs(target-ans)>Math.abs(target-c_ans)){
                        ans=c_ans;
                    }
                    right--;
                    while(right>0 && nums[right]==nums[right+1]){
                        right--;
                    }
                }
            }
        }
        return ans;
    }
}