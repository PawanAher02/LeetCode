class Solution {
    public double findMaxAverage(int[] nums, int k) {
        
        int low=0;
        int high=k-1;
        int sum=0;
        double avg=0;
         double max=0;

        for(int i=0;i<=high;i++){
            sum=sum+nums[i];
        }

        avg=(double)sum/k;
        max=avg;

        while(high<nums.length - 1){

           max=Math.max(avg,max);
            low++;
            high++;

            sum=sum-nums[low-1];
            sum=sum+nums[high];

            avg=(double)sum/k;

              max = Math.max(avg, max);
        }
        return max;
    }
    
}