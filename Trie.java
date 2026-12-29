import java.util.Collections;
import java.util.ArrayList;
import java.util.TreeMap;
import java.util.Comparator;
import java.util.Scanner;
class Trie {
	Trie[] alphabets;
	boolean is_word_end;
	int freq;

	public Trie() {
		alphabets = new Trie[256];
		is_word_end  = false;
		freq = 0;
	}

	public void add_word(String word, int f){
		int n = word.length(); 
		Trie itr = this;
		for (int i=0;i<n;i++){
			int ascii = (int) word.charAt(i);
			if (itr.alphabets[ascii]==null){
				itr.alphabets[ascii] = new Trie();
			}
			itr = itr.alphabets[ascii];
			if (i==n-1){
				itr.is_word_end = true;
				itr.freq += f;
				break;
			}
			
		}	
		System.out.println("Added the word : "+word);
	}

	public void display_words(){
		char[] word = new char[256];
		TreeMap<Integer, ArrayList<String>> mapped = new TreeMap<>(Comparator.reverseOrder());
		display_recursive(word, 0, this, mapped);
		for (Integer ind:mapped.keySet()){
			for (String item:mapped.get(ind)){
				System.out.println(ind+" - "+item);
			}
		}
	}

	

	public static void display_recursive(char[] word, int pos, Trie itr, TreeMap<Integer, ArrayList<String>> mapped) {
		if (itr.is_word_end){
			if (!mapped.containsKey(itr.freq)){
				mapped.put(itr.freq, new ArrayList<>());
			}
			mapped.get(itr.freq).add(new String(word, 0, pos));
		}
		for (int i=0;i<256;i++){
			if (itr.alphabets[i]!=null){
				word[pos] = (char) i;
				display_recursive(word, pos+1, itr.alphabets[i], mapped); 
			}
		}
	}

	public void delete_word(String word){
		Trie itr = this;
		ArrayList<Trie> itr_list = new ArrayList<>();
		boolean word_exists = true;
		int n = word.length();
		for (char ch:word.toCharArray()){
			if (itr.alphabets[(int) ch]!=null){
				itr_list.add(itr);
				itr = itr.alphabets[(int) ch];
			} else {
				return;
			}
		}
		if (itr.is_word_end){
			itr.is_word_end = false;
			int len = itr_list.size();
			int ind = len-1;
			int p_ind = len-2;
			int q = n-1;
			while (!itr_list.isEmpty()){
				if (ind==0){
					break;
				}
				itr = itr_list.get(ind);
				boolean prefix_present = false;
				for (int i=0;i<256;i++){
					if (itr.alphabets[i]!=null){
						prefix_present = true;
						break;
					}
				}
				if (!prefix_present && !itr.is_word_end){
					itr_list.get(p_ind).alphabets[(int) word.charAt(q)] = null;	
					
				}
				itr_list.remove(ind);
				ind--;
				q--;
				p_ind--;	
			}
		} else {
			return;
		}
	}

	public void search(String prefix, int target){
                TreeMap<Integer, ArrayList<String>> mapped = new TreeMap<>(Comparator.reverseOrder());
		char[] buffer = new char[100];
		int len = prefix.length();
		int count = 0;
                this.search_recursive(this, prefix, len,  buffer, 0, 0, mapped);
		for (Integer ind:mapped.keySet()){
			Collections.sort(mapped.get(ind), String.CASE_INSENSITIVE_ORDER);
			for (String item:mapped.get(ind)){
				if (count==target){
					break;
				}
				System.out.println(ind+" - "+item);
				count++;
			}
		}
        }

        public void search_recursive(Trie itr, String prefix, int len, char[] buffer, int ind, int changed, TreeMap<Integer, ArrayList<String>> mapped){
		if (itr.is_word_end && ind>=len){ 
			if (!mapped.containsKey(itr.freq)){
				mapped.put(itr.freq, new ArrayList<>());
			} 
			mapped.get(itr.freq).add(new String(buffer, 0, ind));
		} 
		if (ind>=len){
			for (int i=0;i<256;i++){
				if (itr.alphabets[i]!=null){
					buffer[ind] = (char) i;
					this.search_recursive(itr.alphabets[i], prefix, len, buffer, ind+1, changed+1, mapped);
				}
			}
		} else {
			int ascii = (int) prefix.charAt(ind);
                	for (int i=0;i<256;i++){
                       		if (itr.alphabets[i]!=null){
					if (ascii==i) {
						buffer[ind] = (char) ascii;
						this.search_recursive(itr.alphabets[i], prefix, len, buffer, ind+1, changed, mapped);	
					}
                        	}
                	}
		}	
        }
	
	public void typo_tolerance(String prefix, int target) {
		TreeMap<Integer, ArrayList<String>> mapped = new TreeMap<>();
		char[] buffer = new char[100];
		int len = prefix.length();
		int count = 0;
		this.typo_tolerance_recursive(this, prefix, 0, target, len, buffer, 0, mapped);
		for (Integer ind:mapped.keySet()){
			if (ind>target){
				break;
			}
			Collections.sort(mapped.get(ind), String.CASE_INSENSITIVE_ORDER);
			for (String item:mapped.get(ind)){
				System.out.println(ind+" - "+item);
			}
		}		
	}
		
	public void typo_tolerance_recursive(Trie itr, String prefix, int distance, int allowed, int len, char[] buffer, int pos, TreeMap<Integer, ArrayList<String>> mapped){
		if (itr.is_word_end){
			if (!mapped.containsKey(distance)){
				mapped.put(distance, new ArrayList<>());
			}
			mapped.get(distance).add(new String(buffer, 0, pos));
		}		
		if (pos>=len){
			for (int i=0;i<256;i++){
				if (itr.alphabets[i]!=null){
					buffer[pos] = (char) i; 	
					this.typo_tolerance_recursive(itr.alphabets[i], prefix, distance, allowed, len, buffer, pos+1, mapped);			
				}
			}
		} else {
			for (int i=0;i<256;i++){
				if (itr.alphabets[i]!=null){
					if (prefix.charAt(pos)==(char) i){
						buffer[pos] = (char) i;
						this.typo_tolerance_recursive(itr.alphabets[i], prefix, distance, allowed, len, buffer, pos+1, mapped);
					} else {
						if (distance>allowed){
							continue;
						}
						buffer[pos] = (char) i;
						this.typo_tolerance_recursive(itr.alphabets[i], prefix, distance+1, allowed, len, buffer, pos+1, mapped);
					}
				}
			}
		}
	}

	public void fuzzySearch(String prefix) {
		char[] buffer = new char[100];	
		int n = prefix.length();
		int[][] arr = new int[101][n+1];
		int a = 1;
		for (int i=0;i<101;i++){
			if (i==0){
				int b = 0;
				for (int j=0;j<n+1;j++){
					arr[i][j] = b++;
				}
				continue;
			}
			arr[i][0] = a++;
		}
		TreeMap<Integer, ArrayList<String>> mapped = new TreeMap<>(Comparator.reverseOrder());
		this.fuzzySearch_recursive(this, prefix, arr, buffer, 1, n, 0, mapped);
		for (Integer ind : mapped.keySet()){
			Collections.sort(mapped.get(ind));
			for (String item:mapped.get(ind)){
				System.out.println(ind + " - " + item); 
			}
		} 
	}

	public void fuzzySearch_recursive(Trie itr, String prefix, int[][] arr, char[] buffer, int m, int n, int p_ind, TreeMap<Integer, ArrayList<String>> mapped){
		if (p_ind <= n){
			for (int i=0;i<256;i++){
				if (itr.alphabets[i]!=null){
					if (p_ind>=n-1 && arr[m-1][n]<=1){
						this.completeWord(itr, buffer, p_ind, mapped);
						continue;
					}
					for (int j=1;j<=n;j++){
						int min = Math.min(arr[m-1][1] + 1, arr[m][j-1] + 1);
						if (prefix.charAt(j-1)==(char) i){
							min = Math.min(min, arr[m-1][j-1] + 0);			
						} else {
							min = Math.min(min, arr[m-1][j-1] + 1);
						} 		
						arr[m][j] = min;			
					}
					buffer[p_ind] = (char) i;
					this.fuzzySearch_recursive(itr.alphabets[i], prefix, arr, buffer, m+1, n, p_ind+1, mapped);
				}
			}	
		} else {
			if (arr[m-2][n] <= 1 || arr[m-1][n] <= 1 || arr[m-3][n] <= 1){
				this.completeWord(itr, buffer, p_ind, mapped);
			}
		}
	}		
	
	public void completeWord(Trie itr, char[] buffer, int p_ind, TreeMap<Integer, ArrayList<String>> mapped){
		if (itr.is_word_end){
			if (!mapped.containsKey(itr.freq)){
				mapped.put(itr.freq, new ArrayList<>());
			}
			if (!mapped.get(itr.freq).contains(new String(buffer, 0, p_ind))){
				mapped.get(itr.freq).add(new String(buffer, 0, p_ind));
			}
		}
		for (int i=0;i<256;i++){
			if (itr.alphabets[i]!=null){
				buffer[p_ind] = (char) i;
				this.completeWord(itr.alphabets[i], buffer, p_ind+1, mapped); 
			}
		}
	} 


	public static void main(String[] main){
		Trie sol = new Trie();
		sol.add_word("algorithm", 9500);
		sol.add_word("array", 8000);
		sol.add_word("algebra", 4200);
		sol.add_word("arrays", 3000);
		sol.add_word("allocate", 2800);
		sol.add_word("allocation", 2500);
		sol.add_word("algae", 1200);
		sol.add_word("apple", 700);
		sol.add_word("apply", 700);
		sol.add_word("arrow", 600);
		sol.add_word("bat", 400);
		sol.add_word("bath", 150);
		sol.add_word("alligator", 300);
		
		Scanner scanner = new Scanner(System.in);
		String inp = scanner.nextLine();
		inp = inp.toLowerCase();
		sol.fuzzySearch(inp);	
	}

}
