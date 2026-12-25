
class Solution {

    static class Node {
        Node[] children = new Node[26];
        boolean endOfWord = false;
        int freq;

        public Node() {
            freq = 1;
        }
    }

    static Node root;

    // INSERT
    public static void insert(String word) {

        Node currNode = root;

        for (int i = 0; i < word.length(); i++) {

            int idx = word.charAt(i) - 'a';

            if (currNode.children[idx] == null) {
                currNode.children[idx] = new Node();
            }
            else {
                currNode.children[idx].freq++;
            }

            currNode = currNode.children[idx];
        }

        currNode.endOfWord = true;
    }

    // LONGEST COMMON PREFIX
    public static String longestCommonPrefixUtil(
        Node root, String ans, int totalWords) {

        // If a word ends here, stop.
        if (root.endOfWord) {
            return ans;
        }

        for (int i = 0; i < root.children.length; i++) {

            if (root.children[i] != null) {

                // All words must pass through this node
                if (root.children[i].freq == totalWords) {

                    // Add current character and move forward
                    return longestCommonPrefixUtil(root.children[i],ans + (char)(i + 'a'),totalWords);

                }
            }
        }

        return ans;
    }

    public String longestCommonPrefix(String[] strs) {

        if (strs.length == 0) {
            return "";
        }

        root = new Node();

        for (String str : strs) {
            insert(str);
        }

        return longestCommonPrefixUtil(root, "", strs.length);
    }
}
