class Solution {
    public int minMoves(int[] nums) {
        int min=Integer.MAX_VALUE;
        int sum=0;
        for(int i:nums){
            sum+=i;
            if(min>i)
                min=i;
        }
        return sum-(nums.length*min);
    }
}