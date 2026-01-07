class Solution {
    public List<Integer> findSubstring(String s, String[] words) {
        ArrayList<Integer> ans = new ArrayList<>();
        HashMap<String, Integer> map = new HashMap<>();

        for(int i = 0; i<words.length;i++){
            map.put(words[i], map.getOrDefault(words[i],0)+1);
        }

        int wordLength = words[0].length();
        int wordCount = words.length;
        int stringLength = wordLength*wordCount;
        int lastIndex = s.length()-stringLength;

        int k = 0;

        while(k<wordLength){
            int match = 0;
            int start = k;
            int end = start;
            while(start<=lastIndex && end + wordLength <= s.length()){
                String tempWord  = s.substring(end,end+wordLength);
                if(map.get(tempWord)!=null){
                    while(map.get(tempWord)==0){
                        String tempWord2 = s.substring(start, start+wordLength);
                        map.put(tempWord2, map.get(tempWord2)+1);
                        start+=wordLength;
                        match--;
                    }
                    map.put(tempWord,map.get(tempWord)-1);
                    match++;
                    end+=wordLength;
                }else{
                    while(start<end){
                        tempWord = s.substring(start, start+wordLength);
                        map.put(tempWord, map.get(tempWord)+1);
                        start+=wordLength;
                        match--;
                    }
                    start+=wordLength;
                    end=start;
                }
                if(match==wordCount){
                    ans.add(start);
                }
            }
            while(start<end){
                String tempWord = s.substring(start, start+wordLength);
                map.put(tempWord, map.get(tempWord)+1);
                start+=wordLength;
                match--;
            }
            k++;
        }
        return ans;
    }
}
