
import java.util.Map;

public class Trie {

    public static Node rootNode = new Node();

    public static void main(String[] args) {
        insert(rootNode, "test", 1);
        insert(rootNode, "team", 2);
        insert(rootNode, "te", 3);
        insert(rootNode, "toast", 4);
        insert(rootNode, "ta", 4);
        insert(rootNode, "adana", 4);
        printTrie(rootNode);
    }

    public static void insert(Node currentNode, String word, int freq) {
        if (word == null || word.isEmpty()) {
            return;
        }

        int n = word.length();
        // Node currentNode = rootNode;

        while (true) {
            Edge edge = null;

            for (Map.Entry<String, Edge> childEdgeEntry : currentNode.children.entrySet()) {
                if (childEdgeEntry.getValue().label.startsWith(word.charAt(0) + "")) {
                    edge = childEdgeEntry.getValue();
                    break;
                }
            }

            if (edge == null) {
                Node leafNode = new Node(freq);
                leafNode.isEow = true;
                currentNode.children.put(word, new Edge(word, leafNode));
                return;
            } else {
                String prefix = "";

                if (word.length() >= edge.label.length()) {
                    for (int i = 1; i <= edge.label.length(); i++) {
                        if (edge.label.startsWith(word.substring(0, i))) {
                            prefix = word.substring(0, i);
                        } else {
                            break;
                        }
                    }
                } else {
                    for (int i = 1; i <= word.length(); i++) {
                        if (edge.label.startsWith(word.substring(0, i))) {
                            prefix = word.substring(0, i);
                        } else {
                            break;
                        }
                    }
                }

                if (word.equals(edge.label)) {
                    edge.target.isEow = true;
					edge.target.frequency = freq;
                    return;
                } else if (prefix.equals(word)) {
                    Node splitNode = new Node();
                    splitNode.isEow = true;
                    splitNode.frequency = freq;
                    Node oldNode = edge.target;
                    Edge newEdge = new Edge(edge.label.substring(prefix.length()), oldNode);
                    splitNode.children.put(newEdge.label, newEdge);
                    edge.label = prefix;
                    edge.target = splitNode;
                    return;
                } else if (prefix.equals(edge.label)) {
                    insert(edge.target, word.substring(prefix.length()), freq);
                    return;
                } else {
                    Node splitNode = new Node();
                    Node oldNode = edge.target;
                    Edge leftEdge = new Edge(edge.label.substring(prefix.length()), oldNode);
                    Node newNode = new Node();
                    newNode.isEow = true;
                    newNode.frequency = freq;
                    Edge rightEdge = new Edge(word.substring(prefix.length()), newNode);
                    splitNode.children.put(leftEdge.label, leftEdge);
                    splitNode.children.put(rightEdge.label, rightEdge);
                    edge.label = prefix;
                    edge.target = splitNode;
                    return;
                }

            }
        }

    }

    public static void printTrie(Node node) {
    printTrie(node, "", true);
}

private static void printTrie(Node node, String indent, boolean isLast) {
    if (node == null || node.children.isEmpty()) {
        return;
    }

    int index = 0;
    int size = node.children.size();

    for (Map.Entry<String, Edge> entry : node.children.entrySet()) {
        index++;
        boolean childIsLast = (index == size);
        Edge edge = entry.getValue();
        Node target = edge.target;

        String branch = isLast ? "└── " : "├── ";
        String info = target.isEow ? " [EOW, freq=" + target.frequency + "]" : "";

        System.out.println(indent + branch + edge.label + info + " " + entry.getKey());

        String nextIndent = indent + (isLast ? "    " : "│   ");
        printTrie(target, nextIndent, childIsLast);
    }
}

}
