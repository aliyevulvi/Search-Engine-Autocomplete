
import java.util.ArrayList;
import java.util.Comparator;
import java.util.PriorityQueue;
import java.util.Scanner;
import java.util.concurrent.TimeUnit;

public class Class4Stats {

	public static int suggestionNum = -1;
	public static String choice = "";
	public static String input = "";
	
	public static PriorityQueue<HeapObject> maxHeap = new PriorityQueue<>(
		Comparator.comparingInt((HeapObject obj) -> obj.frequency).reversed()
		.thenComparingInt(obj -> obj.rank)
	);
	public static ArrayList<Integer> topKList = new ArrayList<>();
	public static ArrayList<Node> topKList2 = new ArrayList<>();
	public static long trieStructureBuildTime = 0;
	public static long sparseStructureBuildTime = 0;
	public static long fischerHeunStructureBuildTime = 0;
	public static long rmxqAlgrorithmTime = 0;

	public static long sparseStructureMemoryBytes = 0;
	public static long fischerHeunStructureMemoryBytes = 0;
	public static long baselineStructureMemoryBytes = 0;

	public static void clear() {
		choice = "";
		input = "";
		maxHeap.clear();
		topKList.clear();
		topKList2.clear();
		// maxHeap.clear();
	}

	private static long usedMemoryBytes() {
		Runtime rt = Runtime.getRuntime();
		for (int i = 0; i < 3; i++) {
			rt.gc();
			try {
				Thread.sleep(20);
			} catch (InterruptedException ignored) {
				Thread.currentThread().interrupt();
			}
		}
		return rt.totalMemory() - rt.freeMemory();
	}

	public static void main(String[] args) {

		String[][] inputArray = {
			{"1", "a", "1"},
			{"1", "a", "2"},
			{"1", "a", "3"},
			{"5", "a", "1"},
			{"5", "a", "2"},
			{"5", "a", "3"},
			{"10", "a", "1"},
			{"10", "a", "2"},
			{"10", "a", "3"},
			{"1", "aze", "1"},
			{"1", "aze", "2"},
			{"1", "aze", "3"},
			{"5", "aze", "1"},
			{"5", "aze", "2"},
			{"5", "aze", "3"},
			{"10", "aze", "1"},
			{"10", "aze", "2"},
			{"10", "aze", "3"},
			{"1", "marmara", "1"},
			{"1", "marmara", "2"},
			{"1", "marmara", "3"},
			{"5", "marmara", "1"},
			{"5", "marmara", "2"},
			{"5", "marmara", "3"},
			{"10", "marmara", "1"},
			{"10", "marmara", "2"},
			{"10", "marmara", "3"},
			{"1", "marmaraendprogramcommand", "0"}
		};


		Scanner console = new Scanner(System.in);

		trieStructureBuildTime = System.nanoTime();
		Trie.main(args);
		trieStructureBuildTime = System.nanoTime() - trieStructureBuildTime;

		sparseStructureBuildTime = System.nanoTime();
		sparseStructureMemoryBytes = usedMemoryBytes();
		Sparse.buildStructure(Trie.freqList);
		sparseStructureMemoryBytes = Math.max(0L, usedMemoryBytes() - sparseStructureMemoryBytes);
		sparseStructureBuildTime = System.nanoTime() - sparseStructureBuildTime;

		fischerHeunStructureBuildTime = System.nanoTime();
		fischerHeunStructureMemoryBytes = usedMemoryBytes();
		FischerHeun.buildStructure(Trie.freqList);
		fischerHeunStructureMemoryBytes = Math.max(0L, usedMemoryBytes() - fischerHeunStructureMemoryBytes);
		fischerHeunStructureBuildTime = System.nanoTime() - fischerHeunStructureBuildTime;

		System.out.println("Trie Build Time : " + TimeUnit.NANOSECONDS.toMicros(trieStructureBuildTime));
		System.out.println("Sparse Build Time : " + TimeUnit.NANOSECONDS.toMicros(sparseStructureBuildTime));
		System.out.println("Fischer-Heun Build Time : " + TimeUnit.NANOSECONDS.toMicros(fischerHeunStructureBuildTime));
		System.out.println();
		System.out.println("Sparse Memory Usage : " + sparseStructureMemoryBytes);
		System.out.println("Fischer-Heun Memory Usage : " + fischerHeunStructureMemoryBytes);
		System.out.println("Baseline Memory Usage : " + baselineStructureMemoryBytes);

		while (true) {

			for (int x = 0; x < inputArray.length; x++) {
				String sugNumStr = "sugNum";

				System.out.println("Attempt : " + (x + 1));
				for (int j = 0; j < 3; j++) {
					//while (!sugNumStr.matches("^\\d+$")) {
//					System.out.print("Suggestion Number : ");
//					sugNumStr = console.next();
//				}

//				suggestionNum = Integer.parseInt(sugNumStr);
					suggestionNum = Integer.parseInt(inputArray[x][0]);

					//System.out.print("Search : ");
//				String input = console.next();
					input = inputArray[x][1];

					if (input.equals("marmaraendprogramcommand")) {
						System.exit(0);
					}

					int[] interval = Trie.searchInTrie(null, input);
					if (interval == null) {
						System.out.println("No Suggestion");
						continue;
					}

					//while (!choice.equals("1") && !choice.equals("2") && !choice.equals("3")) {
//						System.out.print("RMxQ Structure [ (1) Sparse / (2) Fischer-Heun / (3) Baseline] : ");
//						choice = console.next();

//						if (choice.equals("0")) {
//							System.exit(0);
//						}
//					}

					if (interval[1] - interval[0] + 1 < suggestionNum) {
						suggestionNum = interval[1] - interval[0] + 1;
					}

					choice = inputArray[x][2];

					if (!choice.equals("3")) {
						rmxqAlgrorithmTime = System.nanoTime();
						maxHeapStructure(interval, Trie.freqList);
						rmxqAlgrorithmTime = System.nanoTime() - rmxqAlgrorithmTime;
					} else {
						rmxqAlgrorithmTime = System.nanoTime();
						baselineStructureMemoryBytes = usedMemoryBytes();
						topKList2 = Baseline.RMxQ(interval, Trie.freqList, Trie.rankedTerms, suggestionNum);
						baselineStructureMemoryBytes = Math.max(0L, usedMemoryBytes() - baselineStructureMemoryBytes);
						rmxqAlgrorithmTime = System.nanoTime() - rmxqAlgrorithmTime;
					}

					//if (!choice.equals("3")) {
//						for (int i = 1; i <= topKList.size(); i++) {
//							System.out.println(i + ". " + Trie.rankedTerms.get(topKList.get(i - 1)) + " : " + Trie.freqList.get(topKList.get(i - 1)));
//						}
//					} else {
//						for (int i = 1; i <= topKList2.size(); i++) {
//							System.out.println(i + ". " + topKList2.get(i - 1).term + " " + topKList2.get(i - 1).frequency);
//						}
//					}

					printStats();
					clear();
				}
			}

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
				int leftIntervalRMxQ = calculate(new int[] {top.interval[0], top.rank - 1}, freqList);
				maxHeap.add(new HeapObject(new int[] {top.interval[0], top.rank - 1}, leftIntervalRMxQ, freqList.get(leftIntervalRMxQ)));
			}

			if (top.interval[1] != top.rank) {
				int rightIntervalRMxQ = calculate(new int[] {top.rank + 1, top.interval[1]}, freqList);
				maxHeap.add(new HeapObject(new int[] {top.rank + 1, top.interval[1]}, rightIntervalRMxQ, freqList.get(rightIntervalRMxQ)));
			}

		}

	}

	public static void printStats() {
		System.out.println("-".repeat(15) + " Stats " + "-".repeat(15));
		System.out.println("RMxQ Algrorithm Time ( " + (choice.equals("1") ? "Sparse" : (choice.equals("2") ? "Fischer-Heun" : "Baseline")) + " )  k = " + suggestionNum + " input = " + input + " : " +
						   TimeUnit.NANOSECONDS.toMicros(rmxqAlgrorithmTime));
		System.out.println("-".repeat(37));
	}

}
