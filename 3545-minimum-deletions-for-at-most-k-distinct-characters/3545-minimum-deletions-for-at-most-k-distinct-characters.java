class Solution {
    public int minDeletion(String s, int k) {
         HashMap<Character, Integer> map = new HashMap<>();

        // Step 1: Count frequency of each character
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);

            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }

        // Step 2: If distinct characters <= k
        if (map.size() <= k) {
            return 0;
        }

        // Step 3: Store frequencies
        ArrayList<Integer> freq = new ArrayList<>(map.values());

        // Step 4: Sort frequencies in ascending order
        Collections.sort(freq);

        // Step 5: Delete characters with minimum frequency
        int deletions = 0;
        int remove = map.size() - k;

        for (int i = 0; i < remove; i++) {
            deletions += freq.get(i);
        }
        return deletions;
        
    }
}