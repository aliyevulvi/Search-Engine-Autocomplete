
import java.util.ArrayList;
import java.util.Collections;
import java.util.PriorityQueue;
import java.util.Scanner;

public class Console {

    public static int suggestionNum = 10;
    public static String choice = "";
    public static PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Collections.reverseOrder());

    public static void clear() {
        choice = "";
        maxHeap.clear();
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

        ArrayList<Integer> results = new ArrayList<>();

        while (!choice.equals("1") && !choice.equals("2")) {
            System.out.print("Choose RMxQ Structure [ (1) Sparse / (2) Fischer-Heun ] : ");
            choice = console.next();

            if (choice.equals("0")) {
                System.exit(0);
            }
        }

        calculate(interval, Trie.freqList);

        System.out.println("Max Heap : " + maxHeap.toString());

//		
//		main(args);
    }

    public static void calculate(int[] interval, ArrayList<Integer> freqList) {
        int sugNum = suggestionNum;

        if (interval[1] - interval[0] + 1 < suggestionNum) {
            sugNum = interval[1] - interval[0] + 1;
        }

        int foundRank = choice.equals("1") ? Sparse.RMxQ(freqList, interval[0], interval[1]) : FischerHeun.RMxQ(interval[0], interval[1]);
        maxHeap.add(freqList.get(foundRank));
        if (maxHeap.size() >= sugNum) {
            return;
        }

        int[] leftInterval = {interval[0], foundRank - 1};
        int[] rightInterval = {foundRank + 1, interval[1]};

        if (foundRank == interval[0]) {

        } else if (foundRank - 1 == interval[0]) {
            maxHeap.add(freqList.get(foundRank - 1));
            if (maxHeap.size() >= sugNum) {
                return;
            }
        } else {
            calculate(leftInterval, freqList);
        }

        if (foundRank == interval[1]) {

        } else if (foundRank + 1 == interval[1]) {
            maxHeap.add(freqList.get(foundRank + 1));
            if (maxHeap.size() >= sugNum) {
                return;
            }
        } else {
            calculate(rightInterval, freqList);
        }

    }
}
