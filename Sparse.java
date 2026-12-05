import java.util.Map;
import java.util.ArrayList;
import java.util.HashMap;

public class Sparse {
	public static int[][] sparseTable = null;

	public static void buildStructure(ArrayList<Integer> freqList) {

		int k = 0;
		while (Math.pow(2, k) <= freqList.size()) {
			k++;
		}

		if (k != 0)
			k--;

		sparseTable = new int[freqList.size()][k + 1];

		for (int i = 0; i < freqList.size(); i++) {
			for (int j = 0; j < k + 1; j++) {
				if (j == 0) {
					sparseTable[i][j] = i;
				} else {
					sparseTable[i][j] = getMaxRank(freqList, i, j);
				}
			}
		}

		printSparseTable(freqList, k);

	}

	public static int getMaxRank(ArrayList<Integer> freqList, int i, int j) {
		int rightIndex = i + (int)Math.pow(2, j) - 1;

		if (rightIndex > freqList.size() - 1) {
			return -1;
		}

		int maxFreqRank = freqList.get(i);
		int rankIndex = i;

		for (int x = i; x < rightIndex; x++) {
			if (freqList.get(x + 1) > maxFreqRank) {
				maxFreqRank = freqList.get(x + 1);
				rankIndex = x + 1;
			}
		}

		return rankIndex;


	}

	public static int RMxQ(ArrayList<Integer> freqList, int i, int j) {
		int k = 0;

		while (true) {
			if ((int)Math.pow(2, k) > j - i + 1) {
				break;
			}
			k++;
		}
		if (k != 0)
			k--;

		System.out.println("k : " + k);
		if (j - i + 1 > (int)Math.pow(2, k)) {
			
//			i + 2^k - 1;
//			sparseTable[i][k]
//			sparseTable[j - (int)Math.pow(2, k) + 1][k]
			
			if (freqList.get(sparseTable[i][k]) > freqList.get(sparseTable[j - (int)Math.pow(2, k) + 1][k])) {
			    return sparseTable[i][k];
			} else if (freqList.get(sparseTable[i][k]) < freqList.get(sparseTable[j - (int)Math.pow(2, k) + 1][k])) {
			    return sparseTable[j - (int)Math.pow(2, k) + 1][k];
			} else {
			    return Math.min(sparseTable[i][k], sparseTable[j - (int)Math.pow(2, k) + 1][k]);
			}
			
			
			//System.out.println("i j " + i + " " + j);
//			if (freqArray.get(RMxQ(freqArray, i, i + (int)Math.pow(2, k) - 1)) > freqArray.get(RMxQ(freqArray, j - (int)Math.pow(2, k) + 1, j))) {
//				System.out.println("boyuk");
//				return RMxQ(freqArray, i, i + (int)Math.pow(2, k) - 1);
//			} else if (freqArray.get(RMxQ(freqArray, i, i + (int)Math.pow(2, k) - 1)) < freqArray.get(RMxQ(freqArray, j - (int)Math.pow(2, k) + 1, j))) {
//				System.out.println("kicik");
//				return RMxQ(freqArray, j - (int)Math.pow(2, k) + 1, j);
//			} else {
//				return Math.min(RMxQ(freqArray, i, i + (int)Math.pow(2, k) - 1), RMxQ(freqArray, j - (int)Math.pow(2, k) + 1, j));
//			}

		} else {
			System.out.println("i j return " + i + " " + j + " " + sparseTable[i][k]);
			return sparseTable[i][k];
		}
	}

	public static void printSparseTable(ArrayList<Integer> freqList, int k) {
		System.out.println("Freq Array");;
		//freqArray.forEach((key, value) -> System.out.print(key + ":" + value + "\t"));
//		System.out.println();
//		System.out.println("-".repeat(25));

		for (int i = 0; i < k + 1; i++) {
			System.out.print((int)Math.pow(2, i) + "   ");
		}
		System.out.println();
		for (int i = 0; i < freqList.size(); i++) {
			for (int j = 0; j < k + 1; j++) {
				System.out.print(sparseTable[i][j] + " | ");
			}
			System.out.println();
		}
	}

}