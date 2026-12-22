import java.util.ArrayList;
import java.util.TreeMap;
import java.util.Comparator;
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

	public TreeMap<Integer, ArrayList<String>> search(String prefix, int target){
                TreeMap<Integer, ArrayList<String>> mapped = new TreeMap<>();
		char[] buffer = new char[100];
                mapped = search_recursive(this, prefix, buffer, 0, 0, target, mapped);
        }

        public TreeMap<Integer, ArrayList<String>> search_recursive(Trie itr, String prefix, char[] buffer, int ind, int changed, int target, TreeMap<Integer, ArrayList<String>>){
                for (int i=0;i<256;i++){
                        if (itr.alphabets[i]!=prefix[position]){
				buffer[ind] = itr.alphabets[i];
				search_recursive(itr	
                        }
                }
        }



	public static void main(String[] main){
		Trie sol = new Trie();
		sol.add_word("apple", 30);
		sol.add_word("banana", 10);
		sol.add_word("cherry", 50);
		sol.add_word("date", 20);
		sol.add_word("elder", 40);
		sol.add_word("banana", 35);
		sol.add_word("fig", 30);
		sol.delete_word("cherry");
		sol.delete_word("grape");
		sol.delete_word("apple");
		sol.display_words();
	}

}
