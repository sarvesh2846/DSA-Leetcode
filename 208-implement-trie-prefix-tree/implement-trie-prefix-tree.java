class Trie {

    static class Node{
        Node[] children = new Node[26];
        boolean endOfWord = false;


        public Node(){
            for(int i = 0; i < children.length; i++){
                children[i] = null;
            }
        }

    }

    Node root;

    public Trie() {
        root = new Node();
    }
    
    public void insert(String word) {
        Node currNode = root;

        for(int i = 0; i < word.length(); i++){
            int idx = word.charAt(i) - 'a';

            if(currNode.children[idx] == null){
                currNode.children[idx] = new Node();
            }    
            currNode = currNode.children[idx];
        }
        currNode.endOfWord = true;
    }
    
    public boolean search(String word) {
        if(word.length() == 0){
            return true;
        }
        Node currNode = root;

        for(int i = 0; i < word.length(); i++){
            int idx = word.charAt(i) - 'a';

            if(currNode.children[idx] == null){
                return false;
            }    
            currNode = currNode.children[idx];
        }
        return currNode.endOfWord;
    }
    
    public boolean startsWith(String prefix) {
        if(prefix.length() == 0){
            return true;
        }
        Node currNode = root;

        for(int i = 0; i < prefix.length(); i++){
            int idx = prefix.charAt(i) - 'a';

            if(currNode.children[idx] == null){
                return false;
            }    
            currNode = currNode.children[idx];
        }
        return true;
    }
}

/**
 * Your Trie object will be instantiated and called as such:
 * Trie obj = new Trie();
 * obj.insert(word);
 * boolean param_2 = obj.search(word);
 * boolean param_3 = obj.startsWith(prefix);
 */