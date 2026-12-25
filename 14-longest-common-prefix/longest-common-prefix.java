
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

    //# LOGIC & CONSIDRATION
    //freq stores how many words pass through a particular Trie node.
    //We use totalWords because we want to check whether a character is present in ALL the input words, not just some of them

    
    public static String longestCommonPrefixUtil(
        Node root, String ans, int totalWords) {

        // Base case 1: A word ends at this node
        if (root.endOfWord) {
            return ans;
        }

        for (int i = 0; i < root.children.length; i++) {

            if (root.children[i] != null) {

                // Base case 2: Character is not common in all words
                if (root.children[i].freq != totalWords) {
                    return ans;
                }

                // Continue traversing the common prefix
                return longestCommonPrefixUtil(root.children[i],ans + (char)(i + 'a'),totalWords);
            }
        }

        return ans;
    }

    public String longestCommonPrefix(String[] strs) {
        //Edge cases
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
