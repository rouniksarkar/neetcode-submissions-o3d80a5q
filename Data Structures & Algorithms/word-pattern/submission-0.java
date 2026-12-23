class Solution {
    public boolean wordPattern(String pattern, String s) {

        String[] words = s.split(" ");

        if(pattern.length()!=words.length){
            return false;
        }
        HashMap<Character, String> Map = new HashMap<>();

        for(int i=0;i<pattern.length();i++){
            char c = pattern.charAt(i);
            String word = words[i];

            if(Map.containsKey(c)){
                if(!Map.get(c).equals(word)){
                    return false;
                }
            } else{
                if(Map.containsValue(word)){
                    return false;
                }
                Map.put(c,word);
            }
        }
        return true;
    }
}