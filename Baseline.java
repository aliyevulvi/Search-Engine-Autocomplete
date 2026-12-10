import java.util.ArrayList;
import java.util.Comparator;

public class Baseline {
	
	public static ArrayList<Node> RMxQ(int[] interval, ArrayList<Integer> freqList, ArrayList<String> rankedTerms, int sugNum) {

		ArrayList<Node> A = new ArrayList<>();

		for (int i = 0; i < freqList.size(); i++) {
			A.add(new Node(i, freqList.get(i), rankedTerms.get(i)));
		}

		ArrayList<Node> subA = new ArrayList<>(A.subList(interval[0], interval[1]+1));
		subA.sort(Comparator.comparingInt((Node n ) -> n.frequency).reversed());
		
		
		ArrayList<Node> topKList = new ArrayList<>(subA.subList(0, sugNum));
		return topKList;

	}


}