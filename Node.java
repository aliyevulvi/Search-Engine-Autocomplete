
import java.util.TreeMap;

public class Node {
    public boolean isEow = false;
    public int frequency = 0;
    public TreeMap<String, Edge> children = new TreeMap<>();
    public int rank = -1;
    public int l = 0;
    public int r = 0;
    
    public Node() {
        
    }
    
    public Node(int freq) {
        this.frequency = freq;
    }
}