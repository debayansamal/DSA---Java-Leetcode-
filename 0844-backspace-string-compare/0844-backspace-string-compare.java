class Solution {
    public boolean backspaceCompare(String s, String t) {
        return getActual(s).equals(getActual(t));
    }

    private String getActual(String input) {
        StringBuilder as = new StringBuilder();
        int hashCount = 0;
        
        for (int i = input.length() - 1; i >= 0; i--) { // Fixed: i-- instead of i++
            if (input.charAt(i) == '#') { // Fixed: charAt instead of chatAt
                hashCount++;
                continue;
            }
            if (hashCount > 0) {
                hashCount--;
            } else {
                as.insert(0, input.charAt(i));
            }
        }
        return as.toString();
    }
}