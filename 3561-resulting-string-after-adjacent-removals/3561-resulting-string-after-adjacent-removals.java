class Solution {
    public String resultingString(String s) {
        int n=s.length();
        int j=-1;
        char[] stack=new char[n];
        for(int i=0;i<n;i++){ //abc
            if(j==-1){
                stack[++j]=s.charAt(i);
            }
            else{
                char curr=stack[j];
                char next=s.charAt(i);
                if(Math.abs(curr-next)==1 || Math.abs(curr-next)==25){
                    j--;
                }
                else{
                    stack[++j]=s.charAt(i);
                }
            }
        }
        return new String(stack,0,j+1);
    }
}