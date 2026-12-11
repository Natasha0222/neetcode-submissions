class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String,List<String>> groups=new HashMap<>();

        for (String word:strs){
            char[] copy = word.toCharArray();
            Arrays.sort(copy);
            String c=new String(copy);

            if (groups.containsKey(c)){
                groups.get(c).add(word);
            }else{
                groups.put(c,new ArrayList<>());
                groups.get(c).add(word); 
            }
        }
        return new ArrayList<>(groups.values());

    }
}