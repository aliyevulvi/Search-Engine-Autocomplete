
import java.util.ArrayList;
import java.util.Comparator;
import java.util.PriorityQueue;
import java.util.Scanner;

public class Console {

    public static int suggestionNum = -1;
    public static String choice = "";
    public static PriorityQueue<HeapObject> maxHeap = new PriorityQueue<>(
            Comparator.comparingInt((HeapObject obj) -> obj.frequency).reversed()
                    .thenComparingInt(obj -> obj.rank)
    );
    public static ArrayList<Integer> topKList = new ArrayList<>();
    public static ArrayList<Node> topKList2 = new ArrayList<>();

    public static void clear() {
        choice = "";
        maxHeap.clear();
        topKList.clear();
        topKList2.clear();
        // maxHeap.clear();
    }

    public static void main(String[] args) {
        Scanner console = new Scanner(System.in);

        Trie.main(args);
        Sparse.buildStructure(Trie.freqList);
        FischerHeun.buildStructure(Trie.freqList);

        while (true) {

            String sugNumStr = "sugNum";

            while (!sugNumStr.matches("^\\d+$")) {
                System.out.print("Suggestion Number : ");
				sugNumStr = console.next();
            }

			suggestionNum = Integer.parseInt(sugNumStr);

            System.out.print("Search : ");
            String input = console.next();

            if (input.equals("marmaraendprogramcommand")) {
                System.exit(0);
            }

            int[] interval = Trie.searchInTrie(null, input);
            if (interval == null) {
                System.out.println("No Suggestion");
                continue;
            }

            while (!choice.equals("1") && !choice.equals("2") && !choice.equals("3")) {
                System.out.print("RMxQ Structure [ (1) Sparse / (2) Fischer-Heun / (3) Baseline] : ");
                choice = console.next();

                if (choice.equals("0")) {
                    System.exit(0);
                }
            }

            if (interval[1] - interval[0] + 1 < suggestionNum) {
                suggestionNum = interval[1] - interval[0] + 1;
            }

            if (!choice.equals("3")) {
                maxHeapStructure(interval, Trie.freqList);
            } else {
                topKList2 = Baseline.RMxQ(interval, Trie.freqList, Trie.rankedTerms, suggestionNum);
            }

            if (!choice.equals("3")) {
                for (int i = 1; i <= topKList.size(); i++) {
                    System.out.println(i + ". " + Trie.rankedTerms.get(topKList.get(i - 1)) + " : " + Trie.freqList.get(topKList.get(i - 1)));
                }
            } else {
                for (int i = 1; i <= topKList2.size(); i++) {
                    System.out.println(i + ". " + topKList2.get(i - 1).term + " " + topKList2.get(i - 1).frequency);
                }
            }

            // clear();
            // Trie.clear();
            // Sparse.clear();
            // FischerHeun.clear();
            choice = "";

        }
    }

    public static int calculate(int[] interval, ArrayList<Integer> freqList) {
        return choice.equals("1") ? Sparse.RMxQ(freqList, interval[0], interval[1]) : FischerHeun.RMxQ(interval[0], interval[1]);
    }

    public static void maxHeapStructure(int[] interval, ArrayList<Integer> freqList) {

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
