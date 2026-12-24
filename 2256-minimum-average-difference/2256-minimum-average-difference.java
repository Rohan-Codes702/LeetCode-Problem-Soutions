class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n=nums.length;
        long prefix=0;
        long total=0;
        long minAvg=Long.MAX_VALUE;
        int index=0;
        for(int i:nums){
            total+=i;
        }

        for(int i=0;i<n;i++){
            prefix+=nums[i];

            long leftside=prefix/(i+1);
            long rigtside=0;
            
            if(i!=n-1){
             rigtside=(total-prefix)/(n-i-1);
            }

            long ans=Math.abs(rigtside-leftside);

            if(ans<minAvg){
                minAvg=ans;
                index=i;
            }
           
        }

        return index;
    }
}