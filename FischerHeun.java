import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;

public class FischerHeun {
	public static ArrayList<Block> blocks = new ArrayList<>();
	public static HashMap<String, int[][]> cartesianNumbers = new HashMap<>();
	public static int blockSize = -1;
	public static ArrayList<Integer> allFreqs = new ArrayList<>();
	public static ArrayList<Integer> blockMaximaList = new ArrayList<>();

	public static void clear() {
		blocks = new ArrayList<>();
		cartesianNumbers = new HashMap<>();
		blockSize = -1;
		allFreqs = new ArrayList<>();
		blockMaximaList = new ArrayList<>();
	}

	public static void buildStructure(ArrayList<Integer> freqList) {
		blockSize = (int)(Math.floor(Math.sqrt(freqList.size())));
		allFreqs = freqList;

		Block block = new Block();
		for (int i = 0; i < freqList.size(); i++) {
			if (i % blockSize == 0) {
				if (i != 0) {
					block.CN();
					blocks.add(block);

					if (!cartesianNumbers.containsKey(block.type)) {

						cartesianNumbers.put(block.type, block.constructBT());
					}
				}

				block = new Block(blockSize);
			}
			block.freqs.add(freqList.get(i));

		}

		block.CN();
		blocks.add(block);

		if (!cartesianNumbers.containsKey(block.type)) {
			cartesianNumbers.put(block.type, block.constructBT());
		}
		
		for (int i = 0; i < blocks.size(); i++) {
		    blockMaximaList.add(blockSize*i + cartesianNumbers.get(blocks.get(i).type)[0][blocks.get(i).freqs.size() - 1]);
		}

		Sparse.buildStructure(freqList, blockMaximaList);


	}

	public static int RMxQ(int i, int j) {
		int firstBlockIndex = i / blockSize;
		int firstFreqIndex = i % blockSize;

		int secondBlockIndex = j / blockSize;
		int secondFreqIndex = j % blockSize;

		// FIRST RMQ

		Block firstBlock = blocks.get(firstBlockIndex);
		int firstRmq = firstBlock.freqs.get(cartesianNumbers.get(firstBlock.type)[firstFreqIndex][firstBlock.freqs.size() - 1]);

		// SECOND RMQ
		Block secondBlock = blocks.get(secondBlockIndex);
		int secondRmq = secondBlock.freqs.get(cartesianNumbers.get(secondBlock.type)[0][secondFreqIndex]);

		if (secondBlockIndex - firstBlockIndex == 1) {
			int rmxq = (int)Math.max(firstRmq, secondRmq);
			if (rmxq == firstRmq) {
				return firstBlockIndex * blockSize + cartesianNumbers.get(firstBlock.type)[firstFreqIndex][firstBlock.freqs.size() - 1];
			} else {
				return secondBlockIndex * blockSize + cartesianNumbers.get(secondBlock.type)[0][secondFreqIndex];
			}
		} else if (firstBlockIndex == secondBlockIndex) {
			return firstBlockIndex * blockSize + cartesianNumbers.get(firstBlock.type)[firstFreqIndex][secondFreqIndex];
		}


		// ARA BLOCKS
		int midRmqIndex = Sparse.RMxQ(allFreqs, firstBlockIndex + 1, secondBlockIndex - 1, 0);
		int midRmq = allFreqs.get(midRmqIndex);

		int rmxq = (int)Math.max(firstRmq, Math.max(secondRmq, midRmq));

		if (rmxq == firstRmq) {
			//return allFreqs.indexOf(firstRmq);
			return firstBlockIndex * blockSize + cartesianNumbers.get(firstBlock.type)[firstFreqIndex][firstBlock.freqs.size() - 1];
		} else if (rmxq == secondRmq) {
			//return allFreqs.indexOf(secondRmq);
			return secondBlockIndex * blockSize + cartesianNumbers.get(secondBlock.type)[0][secondFreqIndex];
		} else {
			return midRmqIndex;
		}
	}

	public static void print() {
		System.out.println("CNN Size : " + cartesianNumbers.size());
		for (Block block : blocks) {
			System.out.println("Block : " + blocks.indexOf(block));
			System.out.println("Type : [ " + block.type + " ]");
			System.out.println(block.freqs);
			System.out.println("Table : ");

			int[][] table = cartesianNumbers.get(block.type);

			for (int i = 0; i < table.length; i++) {
				for (int j = i; j < table.length; j++) {
					System.out.print(table[i][j] + "  ");
				}
				System.out.println();
				System.out.print("   ".repeat(i + 1));
			}
			System.out.println();
		}
	}


	static class Block {
		public String type = "";
		public ArrayList<Integer> freqs = new ArrayList<>();

		public Block(int blockSize) {

		}

		public Block() {

		}

		public void CN() {
			ArrayDeque<Integer> stack = new ArrayDeque<>();

			for (Integer freq : freqs) {
				if (stack.isEmpty()) {
					stack.push(freq);
					type += "1";
				} else {
					while (!stack.isEmpty() && freq > (stack.peek())) {
						stack.pop();
						type += "0";
					}
					stack.push(freq);
					type += "1";

				}
			}

			while (!stack.isEmpty()) {
				stack.pop();
				type += "0";
			}
		}

		public int[][] constructBT() {
			int[][] table = new int[freqs.size()][freqs.size()];

			for (int i = 0; i < freqs.size(); i++) {
				table[i][i] = i;
			}

			for (int i = freqs.size() - 1; i >= 0; i--) {
				for (int j = i; j < freqs.size(); j++) {
					if (i == j) {
						table[i][j] = i;
					} else {
						table[i][j] = freqs.get(table[i][j - 1]) >= freqs.get(table[i + 1][j]) ? table[i][j - 1] : table[i + 1][j] ;
					}
				}
			}
			return table;
		}
	}
}
