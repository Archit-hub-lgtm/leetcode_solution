class Solution {
    public int digitFrequencyScore(int n) {
        HashMap <Integer, Integer> h = new HashMap<>();
        while(n > 0) {
            int x = n % 10;
            h.put(x,h.getOrDefault(x,0)+1);
            n /= 10;
        }
        int sum = 0;
        for(int i : h.keySet()) {
            sum += i * h.get(i);
        }
        return sum;
    }
}