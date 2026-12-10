import java.util.ArrayList;

public class Sparse {
	public static int[][] sparseTable = null;
	public static int[][] sparseTableFischerHeun = null;
	
	public static ArrayList<Integer> allFreqsFH = new ArrayList<>();
	
	public static void clear() {
		sparseTable = null;
		sparseTableFischerHeun = null;
		allFreqsFH = null;
		
	}
	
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

		//printSparseTable(freqList, k);

	}
	
	public static void buildStructure(ArrayList<Integer> allFreqs, ArrayList<Integer> freqList) {
        allFreqsFH = allFreqs;
        
		int k = 0;
		while (Math.pow(2, k) <= freqList.size()) {
			k++;
		}

		if (k != 0)
			k--;

		sparseTableFischerHeun = new int[freqList.size()][k + 1];
		//System.out.println(allFreqs + "  " + k);
//		System.out.println(freqList);

		for (int i = 0; i < freqList.size(); i++) {
			for (int j = 0; j < k + 1; j++) {
				if (j == 0) {
					sparseTableFischerHeun[i][j] = freqList.get(i);
				} else {
					int maksIndeks = getMaxRank(freqList, i, j, 0);
					sparseTableFischerHeun[i][j] = maksIndeks  != -1 ? maksIndeks : -1;
				}
			}
		}

		//printSparseTable(freqList, k);

	}
	
	public static int getMaxRank(ArrayList<Integer> freqList, int i, int j, int onemsiz) {
		int rightIndex = i + (int)Math.pow(2, j) - 1;

		if (rightIndex > freqList.size() - 1) {
			return -1;
		}

		int maxFreqRank = allFreqsFH.get(freqList.get(i));
		int rankIndex = freqList.get(i);

		for (int x = i; x < rightIndex; x++) {
			if (allFreqsFH.get(freqList.get(x+1)) > maxFreqRank) {
				maxFreqRank = allFreqsFH.get(freqList.get(x + 1));
				rankIndex = freqList.get(x+1);
			}
		}
        
		return freqList.indexOf(rankIndex);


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
			
		if (j - i + 1 > (int)Math.pow(2, k)) {
			
			
			if (freqList.get(sparseTable[i][k]) > freqList.get(sparseTable[j - (int)Math.pow(2, k) + 1][k])) {
			    return sparseTable[i][k];
			} else if (freqList.get(sparseTable[i][k]) < freqList.get(sparseTable[j - (int)Math.pow(2, k) + 1][k])) {
			    return sparseTable[j - (int)Math.pow(2, k) + 1][k];
			} else {
			    return Math.min(sparseTable[i][k], sparseTable[j - (int)Math.pow(2, k) + 1][k]);
			}
			

		} else {
			return sparseTable[i][k];
		}
	}

	public static int RMxQ(ArrayList<Integer> freqList, int i, int j, int onemsiz) {
		int k = 0;

		while (true) {
			if ((int)Math.pow(2, k) > j - i + 1) {
				break;
			}
			k++;
		}
		if (k != 0)
			k--;
			
		if (j - i + 1 > (int)Math.pow(2, k)) {
			
			
			if (freqList.get(sparseTableFischerHeun[i][k]) > freqList.get(sparseTableFischerHeun[j - (int)Math.pow(2, k) + 1][k])) {
			    return sparseTableFischerHeun[i][k];
			} else if (freqList.get(sparseTableFischerHeun[i][k]) < freqList.get(sparseTableFischerHeun[j - (int)Math.pow(2, k) + 1][k])) {
			    return sparseTableFischerHeun[j - (int)Math.pow(2, k) + 1][k];
			} else {
			    return Math.min(sparseTableFischerHeun[i][k], sparseTableFischerHeun[j - (int)Math.pow(2, k) + 1][k]);
			}
			

		} else {
			return sparseTableFischerHeun[i][k];
		}
	}

	public static void printSparseTable(ArrayList<Integer> freqList, int k) {
		//freqArray.forEach((key, value) -> System.out.print(key + ":" + value + "\t"));
//		System.out.println();
//		System.out.println("-".repeat(25));

		for (int i = 0; i < k + 1; i++) {
			System.out.print((int)Math.pow(2, i) + "   ");
		}
		System.out.println();
		for (int i = 0; i < freqList.size(); i++) {
			for (int j = 0; j < k + 1; j++) {
				System.out.print(sparseTableFischerHeun[i][j] + " | ");
			}
			System.out.println();
		}
	}


}