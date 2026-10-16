1class Solution {
2    public List<Integer> maxPrimes(int n, int s) {
3        List<Integer> rst=new ArrayList<Integer>();
4        rst=prime(n);
5        int currsum=0;
6        List<Integer> maxP=new ArrayList<Integer>();
7        for(int i=0;i<rst.size();i++){
8            if(currsum+rst.get(i)<=s){
9                maxP.add(rst.get(i));
10                currsum+=rst.get(i);
11            }
12            else
13                break;
14        }
15        return maxP;
16
17    }
18    private static List<Integer> prime(int n){
19        List<Integer> ans=new ArrayList<Integer>();
20        boolean[] isprime=new boolean[n+1];
21        Arrays.fill(isprime,true);
22        isprime[0]=false;isprime[1]=false;
23        int p=2;
24        while(p*p <=n){
25            if(isprime[p])
26                for(int i=p*p;i<=n;i+=p)
27                    isprime[i]=false;
28            p++;
29        }
30        for(int i=2;i<isprime.length;i++)
31            if(isprime[i])
32                ans.add(i);
33        return ans;
34    }
35}