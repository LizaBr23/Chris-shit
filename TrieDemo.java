import java.util.List;
import java.util.Set;
import java.util.Map;
import java.util.ArrayList;   
import java.util.HashSet; 
import java.util.HashMap;  
import java.util.TreeSet;


class TrieNode {
    Map<Character, TrieNode> children = new HashMap<>();
    boolean isEndOfWord = false;
}

class Trie {
    private TrieNode root = new TrieNode();
    

    void insert(String word) {
        TrieNode node = root;
        for (char c : word.toCharArray()) {
            node.children.putIfAbsent(c, new TrieNode());
            node = node.children.get(c);
        }
        node.isEndOfWord = true;
    }
    

    void delete(String word) {
        deleteHelper(root, word, 0);
    }
    
    private boolean deleteHelper(TrieNode node, String word, int index) {
        if (index == word.length()) {
            if (!node.isEndOfWord) return false;
            node.isEndOfWord = false;
            return node.children.isEmpty();
        }
        
        char c = word.charAt(index);
        if (!node.children.containsKey(c)) return false;
        
        TrieNode child = node.children.get(c);
        boolean shouldDeleteChild = deleteHelper(child, word, index + 1);
        
        if (shouldDeleteChild) {
            node.children.remove(c);
            return node.children.isEmpty() && !node.isEndOfWord;
        }
        return false;
    }
    

    List<String> search(String prefix) {
        List<String> result = new ArrayList<>();
        TrieNode node = root;
        
        for (char c : prefix.toCharArray()) {
            if (!node.children.containsKey(c)) return result;
            node = node.children.get(c);
        }
        
        dfs(node, prefix, result);
        return result;
    }
    
    private void dfs(TrieNode node, String current, List<String> result) {
        if (node.isEndOfWord) {
            result.add(current);
        }
        for (char c : node.children.keySet()) {
            dfs(node.children.get(c), current + c, result);
        }
    }
}

public class TrieDemo {
    public static void main(String[] args) {
        Trie trie = new Trie();
        

        System.out.println("=== Inserting words ===");
        String[] words = {"cat", "car", "cart", "dog", "dove"};
        for (String word : words) {
            trie.insert(word);
            System.out.println("Inserted: " + word);
        }
        
       
        System.out.println("\n=== Search prefix 'ca' (before deletion) ===");
        System.out.println("Results: " + trie.search("ca"));
       
        System.out.println("\n=== Deleting 'car' ===");
        trie.delete("car");
        System.out.println("\n=== Search prefix 'ca' (after deletion) ===");
        System.out.println("Results: " + trie.search("ca"));

        System.out.println("\n=== Search prefix 'do' ===");
        System.out.println("Results: " + trie.search("do"));
        
        System.out.println("\n=== Search prefix 'cat' ===");
        System.out.println("Results: " + trie.search("cat"));
    }
}