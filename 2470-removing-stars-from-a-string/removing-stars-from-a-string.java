class Solution {
    public String removeStars(String s) {
        StringBuilder sb = new StringBuilder();
        char ch[] = s.toCharArray();
        for(int i=0; i<ch.length; i++) {
            if(ch[i] != '*') {
                sb.append(ch[i]);
            } else {
                sb.deleteCharAt(sb.length()-1);
            }
        }
        return sb.toString();
    }
}