import java.util.Scanner;

public class Console {
	public static void main(String[] args) {
		Scanner console = new Scanner(System.in);
		
		System.out.print("Search : ");
		String input = console.next();
		
		Trie.main(args);
		int[] interval = Trie.searchInTrie(null, input);
		System.out.println("Answer : " + (interval == null ? "No Suggestion" : "i " +interval[0] + " j " + interval[1]));
		
		//String choice = "";

		//while (!choice.equals("1") && !choice.equals("2")) {
//		    System.out.print("Choose RMxQ Structure [ (1) Sparse / (2) Fischer-Heun ] : ");
//		    choice = console.next();
//		    
//		    if (choice.equals("0")) {
//		        System.exit(0);
//		    }
//		}
//		
//		if (choice.equals("1")) {
//		    
//		} else {
//		    
//		}
//		
//		main(args);
	}
}