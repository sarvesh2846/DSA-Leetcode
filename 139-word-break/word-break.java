
import java.util.*;

class Solution {

    static class Node {
        Node[] children = new Node[26];
        boolean endOfWord = false;

        public Node() {
            for (int i = 0; i < children.length; i++) {
                children[i] = null;
            }
        }
    }

    static Node root;

    // INSERT WORD INTO TRIE
    public static void insert(String word) {

        Node currNode = root;

        for (int i = 0; i < word.length(); i++) {

            int idx = word.charAt(i) - 'a';

            if (currNode.children[idx] == null) {
                currNode.children[idx] = new Node();
            }

            currNode = currNode.children[idx];
        }

        currNode.endOfWord = true;
    }

    // WORD BREAK USING TRIE + RECURSION + MEMOIZATION
    public static boolean wordBreakUtil(String s, int start, Boolean[] dp) {

        // Base case
        if (start == s.length()) {
            return true;
        }

        // Already calculated
        if (dp[start] != null) {
            return dp[start];
        }

        Node currNode = root;

        // Check all possible prefixes
        for (int i = start; i < s.length(); i++) {

            int idx = s.charAt(i) - 'a';

            // Character not found in Trie
            if (currNode.children[idx] == null) {
                break;
            }

            currNode = currNode.children[idx];

            // Current prefix is a valid dictionary word
            if (currNode.endOfWord) {

                // Recursively check the remaining string
                if (wordBreakUtil(s, i + 1, dp)) {

                    return dp[start] = true;
                }
            }
        }

        // No valid combination found
        return dp[start] = false;
    }

    public boolean wordBreak(String s, List<String> wordDict) {

        // Reset Trie for every test case
        root = new Node();

        // Insert all dictionary words
        for (String str : wordDict) {
            insert(str);
        }

        // DP array to store calculated results
        Boolean[] dp = new Boolean[s.length()];

        return wordBreakUtil(s, 0, dp);
    }
}

// WORD BREAK RECURSION DRY RUN

// Dictionary = {"i", "like", "sam", "samsung", "mobile", "ice"}

// Original String = "ilikesamsung"


// STEP 1: First recursive call
// -----------------------------
// wordBreak("ilikesamsung")

// Try different prefixes:

// "i" + "likesamsung"

// search("i") = true
//     |
//     |-- "i" is a valid dictionary word.
//     |-- Now discard "i" logically.
//     |-- Recursively check "likesamsung".

//     wordBreak("likesamsung")


// STEP 2: Second recursive call
// ------------------------------
// wordBreak("likesamsung")

// Try different prefixes:

// "l"     -> Not found
// "li"    -> Not found
// "lik"   -> Not found
// "like"  -> Found!

// search("like") = true
//     |
//     |-- "like" is a valid dictionary word.
//     |-- Now discard "like" logically.
//     |-- Recursively check "samsung".

//     wordBreak("samsung")


// STEP 3: Third recursive call
// -----------------------------
// wordBreak("samsung")

// Try different prefixes:

// "s"      -> Not found
// "sa"     -> Not found
// "sam"    -> Found!

// But wordBreak("sung") will be false,
// so this combination does not work.

// Continue checking other prefixes...

// "samsung" -> Found!

// search("samsung") = true
//     |
//     |-- "samsung" is a valid dictionary word.
//     |-- Now discard "samsung" logically.
//     |-- Remaining string becomes "".

//     wordBreak("")


// STEP 4: BASE CASE
// -----------------
// wordBreak("")

// key.length() == 0

// return true;

// WHY?
// Because the entire original string has been
// successfully divided into valid dictionary words.


// STEP 5: RECURSION RETURNS BACKWARDS
// ------------------------------------

// wordBreak("")
//     |
//     | returns true
//     v
// wordBreak("samsung")
//     |
//     | search("samsung") = true
//     | wordBreak("") = true
//     | BOTH CONDITIONS TRUE
//     |
//     | returns true
//     v
// wordBreak("likesamsung")
//     |
//     | search("like") = true
//     | wordBreak("samsung") = true
//     | BOTH CONDITIONS TRUE
//     |
//     | returns true
//     v
// wordBreak("ilikesamsung")
//     |
//     | search("i") = true
//     | wordBreak("likesamsung") = true
//     | BOTH CONDITIONS TRUE
//     |
//     | returns true


// FINAL ANSWER = true


// SUCCESSFULLY DIVIDED STRING
// ----------------------------

//     "i"  +  "like"  +  "samsung"
//       |       |          |
//      TRUE    TRUE       TRUE

// Every word exists in the Trie,
// so the entire string is valid.
