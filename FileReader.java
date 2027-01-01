import java.io.File;
import java.util.*;
class FileReader {
	public static void main(String[] args) {
		HashSet<String> arr = new HashSet<>();
		HashMap<String, Integer> mapped = new HashMap<>();
		ArrayList<String> testing = new ArrayList<>();
		Trie trie = new Trie();
		int start, end;
		try {
			Scanner scanner = new Scanner(new File("sample.txt"));
			while (scanner.hasNextLine()){
				String line = scanner.nextLine();
				for (String word:line.trim().split(" ")){
					start = 0;
					end = word.length() - 1;
					for (char ch:word.toCharArray()){
						int asci = (int) ch;
						if ((asci>=48 && asci<=57) || (asci>=65 && asci<=90) || (asci>=97 && asci<=122)) {
							break;
						} else {
							start++;
						}					
					}
					for (int i=end;i>-1;i--){
						int asci = (int) word.charAt(i);
						if ((asci>=48 && asci<=57) || (asci>=65 && asci<=90) || (asci>=97 && asci<=122)) {
							break;
						} else {
							end--;
						}					
					}
					if (start>end){
						continue;
					}
					String to_add = word.substring(start, end+1);
					to_add = to_add.toLowerCase();
					arr.add(to_add);
					trie.add_word(to_add, 1);	
				}
			}
			/* This is for word, freq
			while (scanner.hasNextLine()){
				String line = scanner.nextLine();
				String[] words = line.trim().split(" ");
				trie.add_word(words[0], Integer.valueOf(words[1]));
			}
			*/
		} catch (Exception e) {
			System.out.println("Error : "+e.getMessage());
		}
		trie.display_words();
		Scanner scanner2 = new Scanner(System.in);
		String inp = scanner2.nextLine().toLowerCase();
		trie.combinedSearch(trie, inp, 5);
		
	}
}
