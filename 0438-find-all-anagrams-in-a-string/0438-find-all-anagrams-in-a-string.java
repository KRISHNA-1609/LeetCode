class Solution {
    public List<Integer> findAnagrams(String s, String p) {
        int k = p.length();
        List<Integer> result = new ArrayList<>();
        if(k>s.length()) return result;

        int[] freq1 = new int[26];
        int[] freq2 = new int[26];

        for(int i=0;i<k;i++){
            freq1[p.charAt(i)-'a']++;
            freq2[s.charAt(i)-'a']++;
        }
        if(Arrays.equals(freq1,freq2)){
           result.add(0);
        }

        for(int i=k;i<s.length();i++){
            freq2[s.charAt(i)-'a']++;
            freq2[s.charAt(i-k)-'a']--;

            if(Arrays.equals(freq1,freq2)){
                result.add(i-k+1);
            }
        }
        return result;

    }
}