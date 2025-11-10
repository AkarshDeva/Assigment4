class Solution {
    public boolean wordBreak(String s, List<String> wordDict) {
        return canBreak(s, wordDict);
    }

    private boolean canBreak(String s, List<String> wordDict) {
        if (s.length() == 0) {
            return true;
        }

        String temp = "";
        for (int i = 0; i < s.length(); i++) {
            temp += s.charAt(i);
            if (wordDict.contains(temp)) {
                String remaining = s.substring(i + 1);
                if (canBreak(remaining, wordDict)) {
                    return true;
                }
            }
        }
        return false;
    }
}
