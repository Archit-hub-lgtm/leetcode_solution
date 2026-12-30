class Solution {
    public String kthDistinct(String[] arr, int k) {
        HashMap<String,Integer> h = new HashMap<>();

        for(int i=0; i<arr.length; i++) {
            h.put(arr[i], h.getOrDefault(arr[i],0)+1);
        }
        for(String s : arr) {
            if(h.get(s) == 1) {
                k--;
                if(k == 0) {
                    return s;
                }
            }
        }
        return "";
    }
}