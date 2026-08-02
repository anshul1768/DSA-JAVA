class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        List<List<Integer>>res=new ArrayList<>();
        int n=nums.length;
        Arrays.sort(nums);
        for(int i=0;i<n-2;i++){
            if(i>0 && nums[i]==nums[i-1]){
                continue;
            }
            int left=i+1;
            int right=n-1;
            int sum=-nums[i];

            while(left<right){
                int s=nums[left]+nums[right];
                if(s==sum){
                    List<Integer>c_ans=new ArrayList<>();
                    c_ans.add(nums[left]);
                    c_ans.add(nums[right]);
                    c_ans.add(nums[i]);

                    res.add(c_ans);
                    left++;
                    right--;

                    while(left<n-1 && nums[left]==nums[left-1]){
                        left++;
                    }
                    while(right>0 && nums[right]==nums[right+1]){
                        right--;
                    }
                }
                else if(s<sum){
                    left++;
                }
                else{
                    right--;
                }
            }
        }
        return res;
    }
}