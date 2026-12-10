
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class Trie {

	public static Node rootNode = new Node();
	public static int rankValue = 0;
	//public static HashMap<Integer, Integer> freqArray = new HashMap<>();
	public static ArrayList<Integer> freqList = new ArrayList<>();
	public static ArrayList<String> rankedTerms = new ArrayList<>();

	public static void clear() {
		rootNode = new Node();
		rankValue = 0;
		freqList = new ArrayList<>();
		rankedTerms.clear();
	}
	
	public static void main(String[] args) {
		HashMap<String, Integer> data = FileReader.read();

		if (data == null) {
			System.out.println("Error Occured");
			return;
		}
		//System.out.println("Data Size : " + data.size());
		data.forEach((key, value) -> insert(rootNode, key, value));
		//insert(rootNode, "test", 1);
//		insert(rootNode, "team", 2);
//		insert(rootNode, "te", 3);
//		insert(rootNode, "toast", 4);
//		insert(rootNode, "adana", 4);
		rankTrie(rootNode, "");
		//Sparse.buildStructure(freqList);
		//FischerHeun.buildStructure(freqList);
		//int rmxq = FischerHeun.RMxQ(1,6);
		//System.out.println("FH RMxQ Rank : " + rmxq + " Freq : " + freqList.get(rmxq));
		//int a = 0;
//		for (int i = 0; i < freqList.size(); i++) {
//		    System.out.print(i+":"+freqList.get(i)+"\t");
//		}
//		System.out.println();
		//int rmxq = Sparse.RMxQ(freqList, 1, 6);
		//System.out.println("\nRMxQ Sparse RMxQ Rank : " + rmxq + " Freq : " + freqList.get(rmxq));
		//try {
//			JsonMaker.exportToJson(rootNode, "visual/trie_data.json", -1);
//		} catch (Exception e) {
//			e.printStackTrace();
//		}
		//System.out.println("root");
		//printTrie(rootNode);
//		System.out.println();
		//freqArray.forEach((key, value) -> System.out.print(key + ":" + value + "\t"));
		//System.out.println();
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

	//public static void rankTrie(Node currNode) {
//        if (currNode.children.isEmpty()) {
//            currNode.rank = rankValue;
//            rankValue++;
//            return;
//        }
//
//        for (Map.Entry<String, Edge> es : currNode.children.entrySet()) {
//            rankTrie(es.getValue().target);
//        }
//    }

	public static void rankTrie(Node currNode, String str) {
		if (currNode.children.isEmpty()) {
			currNode.rank = rankValue;
			currNode.l = rankValue;
			currNode.r = rankValue;
			freqList.add(currNode.frequency);
			rankedTerms.add(str);
			rankValue++;
			return;
		}

		if (currNode.isEow) {
			currNode.rank = rankValue;
			freqList.add(currNode.frequency);
			rankedTerms.add(str);
			rankValue++;
		}

		for (Map.Entry<String, Edge> es : currNode.children.entrySet()) {
			rankTrie(es.getValue().target, str + es.getValue().label);
		}

		int counter = 0;
		for (Map.Entry<String, Edge> es : currNode.children.entrySet()) {
			if (counter == 0) currNode.l = currNode.isEow ? currNode.rank : es.getValue().target.l;
			if (counter == currNode.children.size() - 1) currNode.r = es.getValue().target.r;

			counter++;
		}


	}

	public static void printTrie(Node node) {
		printTrie(node, "", true);
	}

	private static void printTrie(Node node, String indent, boolean isLast) {
		if (node == null) {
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
			String info = target.isEow ? " --> [EOW, freq=" + target.frequency + " rank_inter = (" + target.l + ":" + target.r + ") ]" : " --> [ NotEow rank_inter = (" + target.l + ":" + target.r + ") ]";

			System.out.println(indent + branch + edge.label + info);

			String nextIndent = indent + (isLast ? "    " : "│   ");
			printTrie(target, nextIndent, childIsLast);
		}
	}

	public static int[] searchInTrie(Node curr, String str) {
        if (curr == null)
            curr = rootNode;
        
        int[] interval = new int[2];
        for (Map.Entry<String, Edge>  es : curr.children.entrySet()) {
            if (es.getValue().label.startsWith(str)) {
                interval[0] = es.getValue().target.l;
                interval[1] = es.getValue().target.r;
                return interval;
            } else if (str.startsWith(es.getValue().label)) {
                return searchInTrie(es.getValue().target, str.substring(es.getValue().label.length(), str.length()));
            }
        }
        
        return null;
	}


}
