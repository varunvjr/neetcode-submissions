class Solution {
    public int lengthOfLongestSubstring(String s) {
        HashSet<Character>set = new HashSet<>();
        int maxLen = 0;
        if(s.isEmpty())
            return 0;
        StringBuilder sb = new StringBuilder();
        for(int winEnd = 0;winEnd<s.length();winEnd++){
            char ch = s.charAt(winEnd);
            if(set.contains(ch)){
               set.remove(ch);
               String temp = sb.toString();
               int pos = temp.indexOf(ch);
               sb.setLength(0);
               sb.append(temp.substring(pos+1));

            }
            set.add(ch);
            sb.append(ch);
            maxLen = Math.max(sb.length(),maxLen);
        }
        return maxLen;
        
    }
}
