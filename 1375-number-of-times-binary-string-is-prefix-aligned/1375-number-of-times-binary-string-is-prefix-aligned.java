class Solution {
    public int numTimesAllBlue(int[] flips) {
        int n=flips.length;
        int cnt=0;
        int flip=0;
        for(int i=0;i<n;i++){
            flip=Math.max(flip,flips[i]);
            if(flip==i+1)
                cnt++;
        }
        return cnt;
    }
}