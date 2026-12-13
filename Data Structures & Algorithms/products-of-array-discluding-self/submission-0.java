class Solution {
    public int[] productExceptSelf(int[] nums) {
        int prefix=1;
        int suffix=1;
        int[]output=new int[nums.length];
        output[0]=prefix;
        for (int i=1; i<nums.length; i++){
            output[i]=output[i-1]*nums[i-1];
        }
        for(int x=output.length-1; x>-1; x--){
            output[x]=suffix*output[x];
            suffix=suffix*nums[x];
        }
        return output;
    }
}  
