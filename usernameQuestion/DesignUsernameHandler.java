package usernameQuestion;
import java.util.Scanner;

public class DesignUsernameHandler {

    public static class TrieNode {
        boolean isWord;
        TrieNode[] chars;

        public TrieNode(){
            isWord = false;
            chars = new TrieNode[64];

            //  0 - 25 represents a - z
            // 26 - 51 represents A - Z
            // 52 - 61 represents 0 - 9
            // 62      represents @
            // 63      represents #
        }
    }

    public static int getIdx(char ch){
        if(ch >= 'a' && ch <= 'z') return ch - 'a';
        if(ch >= 'A' && ch <= 'Z') return 26 + (ch - 'A');
        if(ch >= '0' && ch <= '9') return 52 + (ch - '0');
        if(ch == '@') return 62;
        if(ch == '#') return 63;
        
        return -1;
    }

    public static boolean isValid(String s){
        for(int i = 0; i < s.length(); i++){
            int idx = getIdx(s.charAt(i));
            if(i == 0 && (idx < 0 || idx > 51)) return false;
            if(i > 0 && idx < 0) return false; 
        }

        return true;
    }

    public static boolean insertUsername(TrieNode node, String s){
        
        for(char ch : s.toCharArray()){
            int idx = getIdx(ch);

            if(node.chars[idx] == null){
                node.chars[idx] = new TrieNode();
            }

            node = node.chars[idx];
        }

        return node.isWord ? false : (node.isWord = true);
    }
    public static void main(String[] args) {

        TrieNode node = new TrieNode();
        Scanner sc = new Scanner(System.in);

        for(int i = 0; i < 5; i++){
            System.out.print("Enter username " + i + " : ");
            String username = sc.nextLine();

            if(!isValid(username)){
                System.out.println("Username is invalid");
                continue;
            }

            if(insertUsername(node, username)){
                System.out.println("Username stored successfully");
            }
            else{
                System.out.println("Username already exist");
            }
        }

        sc.close();
    }
}
