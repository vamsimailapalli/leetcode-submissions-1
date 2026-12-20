class Solution {
    public char findTheDifference(String s, String t) {
        int ss=0;
        int ts=0;
        for(int i=0;i<s.length();i++){
            ss=ss+s.charAt(i);
        }
        for(int i=0;i<t.length();i++){
            ts=ts+t.charAt(i);
        }
        int res=ts-ss;
        return (char)(res);
        
    }
}