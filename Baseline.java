import java.util.ArrayList;
import java.util.Comparator;

public class Baseline {
	
	public static ArrayList<Integer> RMxQ(int[] interval, ArrayList<Integer> freqList, int sugNum) {
	    int i = interval[0];
	    int j = interval[1];
	    ArrayList<Integer> subList = new ArrayList<>(freqList.subList(i, j+1));
	    
	    ArrayList<Integer> sortedList = new ArrayList<>(subList.subList(0, subList.size()));
	    sortedList.sort(Comparator.reverseOrder());
	    
	    ArrayList<Integer> topKList = new ArrayList<>();
	    
	    for (Integer el : sortedList) {
	        topKList.add(subList.indexOf(el));
	    }
	    
	    return new ArrayList<>(topKList.subList(0, sugNum));
	}
}