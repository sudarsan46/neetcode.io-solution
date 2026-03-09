class Solution {
    public int[] getConcatenation(int[] nums) {
        int n=nums.length;
        int newarr[]=new int[n+n];
        for(int i=0;i<nums.length;i++){
            newarr[i]=nums[i];
            newarr[i+n]=nums[i];
        }
        return newarr;
        
    }
}
