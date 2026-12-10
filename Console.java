
import java.util.ArrayList;
import java.util.Comparator;
import java.util.PriorityQueue;
import java.util.Scanner;

public class Console {

    public static int suggestionNum = 2;
    public static String choice = "";
    public static PriorityQueue<HeapObject> maxHeap = new PriorityQueue<>(
            Comparator.comparingInt((HeapObject obj) -> obj.frequency).reversed()
                    .thenComparingInt(obj -> obj.rank)
    );
    public static ArrayList<Integer> topKList = new ArrayList<>();


    public static void clear() {
        choice = "";
        // maxHeap.clear();
    }

    public static void main(String[] args) {
        Scanner console = new Scanner(System.in);

        clear();
        Trie.clear();
        Sparse.clear();
        FischerHeun.clear();

        System.out.print("Search : ");
        String input = console.next();

        Trie.main(args);
        Sparse.buildStructure(Trie.freqList);
        FischerHeun.buildStructure(Trie.freqList);
        int[] interval = Trie.searchInTrie(null, input);
        System.out.println("Answer : " + (interval == null ? "No Suggestion" : "i " + interval[0] + " j " + interval[1]));

        if (interval == null) {
            main(args);
            return;
        }


        while (!choice.equals("1") && !choice.equals("2")) {
            System.out.print("Choose RMxQ Structure [ (1) Sparse / (2) Fischer-Heun ] : ");
            choice = console.next();

            if (choice.equals("0")) {
                System.exit(0);
            }
        }

        maxHeapStructure(interval, Trie.freqList);

        System.out.println("Top K : " + topKList);

        // System.out.println("Max Heap : " + maxHeap.toString());
//		
//		main(args);
    }

    public static int calculate(int[] interval, ArrayList<Integer> freqList) {
        return choice.equals("1") ? Sparse.RMxQ(freqList, interval[0], interval[1]) : FischerHeun.RMxQ(interval[0], interval[1]);
    }

    public static void maxHeapStructure(int[] interval, ArrayList<Integer> freqList) {

        if (interval[1] - interval[0] + 1 < suggestionNum) {
            suggestionNum = interval[1] - interval[0] + 1;
        }

        int firstRank = calculate(interval, freqList);
        maxHeap.add(new HeapObject(interval, firstRank, freqList.get(firstRank)));

        while (topKList.size() < suggestionNum) {
            HeapObject top = maxHeap.poll();
            topKList.add(top.rank);

            if (top.interval[0] != top.rank) {
                int leftIntervalRMxQ = calculate(new int[]{top.interval[0], top.rank - 1}, freqList);
                maxHeap.add(new HeapObject(new int[]{top.interval[0], top.rank - 1}, leftIntervalRMxQ, freqList.get(leftIntervalRMxQ)));
            }

            if (top.interval[1] != top.rank) {
                int rightIntervalRMxQ = calculate(new int[]{top.rank + 1, top.interval[1]}, freqList);
                maxHeap.add(new HeapObject(new int[]{top.rank + 1, top.interval[1]}, rightIntervalRMxQ, freqList.get(rightIntervalRMxQ)));
            }

        }

    }


}
