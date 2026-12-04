class Solution {
    public int findNumbers(int[] nums) {
        int digit=0;
        for(int i=0;i<nums.length;i++){
            int num=nums[i];
            int digits=0;
            while(num>0){
                num=num/10;
                digits++;
            }
              if(digits%2==0){
                digit++;
              }
        }
        return digit;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna