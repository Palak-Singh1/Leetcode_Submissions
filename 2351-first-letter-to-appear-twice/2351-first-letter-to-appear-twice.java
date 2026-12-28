class Solution {
    public char repeatedCharacter(String s) {
    Map<Character,Integer> map = new HashMap<>() ;
    for(int i = 0 ; i<s.length();i++){
        char ch = s.charAt(i);
        map.put(ch, map.getOrDefault(ch, 0) + 1);
 }
    for (char ch : map.keySet()) {
            if (map.get(ch) > 1) {
                map.put(ch, 2);
            } else {
                map.put(ch, 0);
            }
}
    for(int i = 0 ; i< s.length();i++){
       char ch = s.charAt(i);
        if (map.get(ch) == 2) {
            map.put(ch,1);
    }
        else if(map.get(ch) == 1){
            return ch;
    }    
}
    return ' ';
}}