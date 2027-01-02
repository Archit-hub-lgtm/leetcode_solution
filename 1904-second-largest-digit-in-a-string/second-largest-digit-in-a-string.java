class Solution {
    public int secondHighest(String s) {
        int max = -1;
        int sec_max = -1;
        for(int i=0; i<s.length(); i++) {
            char ch = s.charAt(i);
            if(Character.isDigit(ch)) {
                int num = ch - '0';
                if(num > max) {
                    sec_max = max;
                    max = num;
                } else if(num > sec_max && num != max) {
                    sec_max = num;
                }
            }
        }
        return sec_max;
    }
}