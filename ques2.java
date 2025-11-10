 import java.util.*;
 class ques2 {
    public List<String> wordBreak(String s, List<String> wordDict) {
        return canBreak(s, wordDict);
    }

    private List<String> canBreak(String s, List<String> wordDict) {
        List<String> result = new ArrayList<>();

        if (s.length() == 0) {
            return result;
        }

        String temp = "";
        for (int i = 0; i < s.length(); i++) {
            temp += s.charAt(i);

            if (wordDict.contains(temp)) {
                if (i == s.length() - 1) {
                    result.add(temp);
                } else {
                    List<String> subList = canBreak(s.substring(i + 1), wordDict);
                    for (String str : subList) {
                        result.add(temp + " " + str);
                    }
                }
            }
        }

        return result;
    }
}
