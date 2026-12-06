class Solution {
    public boolean wordBreak(String s, List<String> wordDict) {
       
        Set<String> wordSet = new HashSet<>(wordDict);
      
        Boolean[] dp = new Boolean[s.length()];
        return solve(s, wordSet, 0, dp);
    }

    private boolean solve(String s, Set<String> wordSet, int start, Boolean[] dp) {
        if (start == s.length()) {
            return true;
        }

        if (dp[start] != null) {
            return dp[start];
        }

        for (int end = start + 1; end <= s.length(); end++) {
            String sub = s.substring(start, end);
            if (wordSet.contains(sub) && solve(s, wordSet, end, dp)) {
                dp[start] = true;
                return true;
            }
        }

        dp[start] = false;
        return false;
    }
}