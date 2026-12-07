class Pair{
    String word;
    int step;
    Pair(String word,int step){
        this.word=word;
        this.step=step;
    }
}
class Solution {
    public int ladderLength(String beginWord, String endWord, List<String> wordList) {
        Queue<Pair>qq=new LinkedList<>();
        Set<String>st=new HashSet<>();
        for(int i=0;i<wordList.size();i++){
            st.add(wordList.get(i));
        }

        qq.add(new Pair(beginWord,1));
        st.remove(beginWord);

        while(!qq.isEmpty()){
            Pair p=qq.poll();
            String w=p.word;
            int s=p.step;

            if(w.equals(endWord)==true)return s;

            for(int i=0;i<w.length();i++){
                for(char ch='a';ch<='z';ch++){
                    char arrW[]=w.toCharArray();

                    arrW[i]=ch;
                    String nw=new String(arrW);

                    if(st.contains(nw)){
                        qq.add(new Pair(nw,s+1));
                        st.remove(nw);
                    }

                }
            }
        }
        return 0;
    }
}