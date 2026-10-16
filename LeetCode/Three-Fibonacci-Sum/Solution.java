1class Solution {
2    public boolean threeFibonacciSum(int n) {
3        int a=0,b=1,c=1;
4        while(a+b+c<n){
5            a=b;
6            b=c;
7            c=a+b;
8        }
9        if(2*c==n)
10            return true;
11        else
12            return false;
13    }
14}