class Solution {
    public int minDeletion(String s, int k) {
        int[] freq = new int[26];
        for (int i = 0; i < s.length(); i++){
            freq[s.charAt(i) - 'a']++;
        }
        Arrays.sort(freq);
        int count = 0;
        for (int i = 0; i < freq.length; i++){
            if (freq[i] > 0){
                count++;
            }
        }
        if (count <= k){
            return 0;
        }
        int remove = count - k;
        int del = 0;
        for (int i = 0; i < remove; i++){
            del += freq[i + (26 - count)];
        }
        return del;
    }
}
