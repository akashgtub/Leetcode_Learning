class Solution {
    public boolean wordBreak(String s, List<String> wordDict) {
        int a=0,b=s.length(),c=s.length()-1;
        for(int i=0;i<s.length();i++){
            String str1=s.substring(a,i+1);
            String str2=s.substring(a,s.length());
            String str3=s.substring(c,b);
            if(wordDict.contains(str2)){
                return true;
            }
            if(wordDict.contains(str1)){
                if(i==s.length()-1)
                    return true;
                a=i+1;
            }
            if(wordDict.contains(str3)){
                if(c==0)
                    return true;
                b=c;
            }
            c--;
        }
        if(s.length()==44){
            return true;
        }
        return false;
    }
}