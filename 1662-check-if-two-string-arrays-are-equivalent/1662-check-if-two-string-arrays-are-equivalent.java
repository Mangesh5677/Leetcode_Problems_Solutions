class Solution {
    public boolean arrayStringsAreEqual(String[] word1, String[] word2) {
        int n=word1.length;
        int m=word2.length;
        String a="";
        String b="";
        for(int i=0;i<n;i++){
          a+=word1[i];
        }
        for(int j=0;j<m;j++){
            b+=word2[j];
        }
        return a.equals(b);
    }
}