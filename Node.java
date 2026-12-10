
import java.util.TreeMap;

public class Node {
    public boolean isEow = false;
    public int frequency = 0;
    public TreeMap<String, Edge> children = new TreeMap<>();
    public int rank = -1;
    public int l = 0;
    public int r = 0;
    public String term = "";
    
    public Node() {
        
    }

    public Node (int rank, int frequency, String term) {
        this.rank = rank;
        this.frequency = frequency;
        this.term = term;
    }
    
    public Node(int freq) {
        this.frequency = freq;
    }
}