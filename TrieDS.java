public class TrieDS {

    public static class TrieNode {
        boolean isWord;
        TrieNode[] arr;

        public TrieNode(){
            isWord = false;
            arr = new TrieNode[26];
        }
    }

    public static void insert(TrieNode root, String s){

        TrieNode node = root;

        for(char ch : s.toCharArray()){
            int idx = ch - 'a';

            if(node.arr[idx] == null){
                node.arr[idx] = new TrieNode();
            }

            node = node.arr[idx];
        }

        node.isWord = true;
    }


    public static void main(String[] args) {
        String s = "hello";

        TrieNode root = new TrieNode();

        insert(root, s);



    }
}
