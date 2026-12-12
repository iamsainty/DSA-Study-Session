package usernameQuestion;
import java.util.Scanner;

public class Question {
    public static class TrieNode {
        boolean isWord;
        TrieNode[] arr;

        public TrieNode() {
            isWord = false;
            arr = new TrieNode[122];
        }
    }

    public static boolean search(TrieNode root, String s) {
        TrieNode node = root;
        for (char ch : s.toCharArray()) {
            int idx = java.lang.Math.abs(ch - 'z');
            if (node.arr[idx] == null)
                return false;
            node = node.arr[idx];
        }
        return node.isWord;
    }

    public static void insert(TrieNode root, String s) {
        System.out.println(s);
        TrieNode node = root;
        for (char ch : s.toCharArray()) {
            // ch = Character.toLowerCase(ch);
            int idx = java.lang.Math.abs(ch - 'z');

            if (node.arr[idx] == null) {
                node.arr[idx] = new TrieNode();
            }

            node = node.arr[idx];
        }

        node.isWord = true;
    }

    public static void main() {
        // System.out.println("Enter your username");
        // Scanner sc = new Scanner(System.in);
        // String name = sc.nextLine();
        // System.out.println(name);
        // int i = 0;
        // Boolean isValid = true;
        // for(char ch : name.toCharArray()){
        // if( i == 0 ){
        // if((ch >= 'a' && ch <= 'z') || (ch >= 'A' && ch <= 'Z')) {
        // i++;
        // continue;
        // }else{
        // isValid = false;
        // System.out.println("First letter should be uppercase or lowercase alphabet");
        // }
        // }else{
        // i++;
        // if((ch >= 'a' && ch <= 'z') || (ch >= 'A' && ch <= 'Z') || (ch >= '0' && ch
        // <= '9') || (ch == '#') || (ch == '@')|| (ch == ' ')){
        // continue;
        // }else{
        // System.out.println("Invalid character used");
        // isValid = false;
        // break;
        // }
        // }
        // }
        // // System.out.println("Good");
        // if(isValid){
        // TrieNode root = new TrieNode();
        // System.out.println("1");
        // insert(root, "jan");
        // System.out.println("2");
        // insert(root, "Jan");
        // System.out.println("3");
        // insert(root, "Janhvi Pandey");
        // System.out.println("4");
        // System.out.println(name);
        // Boolean res = search(root, name);
        // System.out.println(res);
        // if(search(root, name)){
        // System.out.println("Username already exists");
        // }else{
        // System.out.println("5");
        // System.out.println(name);
        // insert(root, name);
        // System.out.println("Username added");
        // }
        // }

        // System.out.println("Enter your username");
        // Scanner sc = new Scanner(System.in);
        // String s1 = sc.nextLine();

        // TrieNode root = new TrieNode();
        // if(search(root, s1)){
        // System.out.println("Username already exists");
        // }else{
        // insert(root, s1);
        // System.out.println("Username added");
        // }
        // System.out.println("1");

        // System.out.println("Enter your username");
        // // Scanner sc = new Scanner(System.in);
        // String s2 = sc.nextLine();

        // // TrieNode root = new TrieNode();
        // if(search(root, s2)){
        // System.out.println("Username already exists");
        // }else{
        // insert(root, s2);
        // System.out.println("Username added");
        // }
        // System.out.println("2");

        TrieNode root = new TrieNode();
        for (int i = 0; i < 5; i++) {
            System.out.println("Enter your username");
            Scanner sc = new Scanner(System.in);
            String name = sc.nextLine();
            int j = 0;
            Boolean isValid = true;
            for (char ch : name.toCharArray()) {
                if (j == 0) {
                    if ((ch >= 'a' && ch <= 'z') || (ch >= 'A' && ch <= 'Z')) {
                        j++;
                        continue;
                    } else {
                        isValid = false;
                        System.out.println("First letter should be uppercase or lowercase alphabet");
                    }
                } else {
                    if ((ch >= 'a' && ch <= 'z') || (ch >= 'A' && ch <= 'Z') || (ch >= '0' && ch <= '9') || (ch == '#')
                            || (ch == '@') || (ch == ' ')) {
                        continue;
                    } else {
                        System.out.println("Invalid character used");
                        isValid = false;
                        break;
                    }
                }
            }
            if (isValid) {
                if (search(root, name)) {
                    System.out.println("Username already exists");
                } else {
                    insert(root, name);
                    System.out.println("Username added");
                }
            }

        }

    }
}