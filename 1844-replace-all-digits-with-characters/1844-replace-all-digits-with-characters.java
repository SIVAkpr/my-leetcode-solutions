class Solution {
    public String replaceDigits(String s) {
        StringBuilder str=new StringBuilder(s);
        for(int i=1;i<s.length();i+=2){
            char c= (char) (str.charAt(i-1)+(str.charAt(i)-'0'));
            System.out.println(c);
            str.setCharAt(i,c);
            System.out.println(str);
        }
        return str.toString();
    }
}