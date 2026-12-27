class Solution {
    public int maxFreqSum(String s) {
        HashMap<Character,Integer> h = new HashMap<>();
        for(int i=0; i<s.length(); i++) {
            h.put(s.charAt(i),h.getOrDefault(s.charAt(i),0)+1);
        }
        int vow = 0;
        int cons = 0;
        for(char ch : h.keySet()) {
            if(ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
                if(h.get(ch) > vow) {
                    vow = h.get(ch);
                }
            } else {
                if(h.get(ch) > cons) {
                    cons = h.get(ch);
                }
            }
        }
        return vow + cons;
    }
}