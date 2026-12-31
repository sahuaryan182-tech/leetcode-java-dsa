class Pair{
    String frist;
    int seconed;
    Pair(String _frist, int _seconed){
        this.frist = _frist;
        this.seconed = _seconed;
    }
}

class Solution {
    public int ladderLength(String beginWord, String endWord, List<String> wordList) {
        Queue<Pair> q = new LinkedList<>();
        q.add(new Pair(beginWord, 1));
        HashSet<String> st = new HashSet<>();
        for(int i = 0; i<wordList.size(); i++){
            st.add(wordList.get(i));
        }
        //Mark as Visited in Set
        st.remove(beginWord);
        while(!q.isEmpty()){
            Pair curr = q.poll();
            String word = curr.frist;
            int steps = curr.seconed;
            if(word.equals(endWord) == true) return steps;
            // hot -> aot
            for(int i = 0; i<word.length(); i++){
                for(char ch = 'a'; ch<='z'; ch++){
                    char[] charArray = word.toCharArray(); //['h', 'o', 't']
                    charArray[i] = ch; // replace a word hot -> aot
                    String replaceWord = new String(charArray); //aot -> ['a', 'o', 't']
                    if(st.contains(replaceWord) == true){
                        st.remove(replaceWord);
                        q.add(new Pair(replaceWord, steps + 1));
                    }
                }
            }
        }
        return 0;
    }
}