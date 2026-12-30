class Solution {
    public int canBeTypedWords(String text, String brokenLetters) {
     Map<Character, Integer> map = new HashMap<>();

        for (int i = 0; i < brokenLetters.length(); i++) {
            char ch = brokenLetters.charAt(i);
            map.put(ch, 1);
        }

        String[] words = text.split(" ");
        int count = 0;

        for (String word : words) {
            boolean canType = true;

            for (int i = 0; i < word.length(); i++) {
                char ch = word.charAt(i);

                if (map.containsKey(ch)) {
                    canType = false;
                    break;
                }
            }

            if (canType) {
                count++;
            }
        }

        return count;
    }
}