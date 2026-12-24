class Solution {
    public int lengthOfLongestSubstring(String s) {
        // int left = 0;
        // int right = 0;
        // int maxSum = 0;
        // HashSet<Character> set = new HashSet<>();
        // for(right = 0; right < s.length(); right++){
        // while(set.contains(s.charAt(right))){
        // set.remove(s.charAt(left));
        // left++;
        // }
        // set.add(s.charAt(right));
        // int length = right - left + 1;
        // maxSum = Math.max(maxSum,length);
        // }
        // return maxSum;
        int n = s.length();
        int maxlen = 0 ;
        for(int i = 0; i < n; i++){
            int [] hash = new int[256];
            for(int j = i; j < n; j++){
            if(hash[s.charAt(j)] == 1){
                break;
            }
            hash[s.charAt(j)] = 1;
            int len = j-i+1;
            maxlen = Math.max(maxlen,len);
            }
        }
        return maxlen;
    }
}