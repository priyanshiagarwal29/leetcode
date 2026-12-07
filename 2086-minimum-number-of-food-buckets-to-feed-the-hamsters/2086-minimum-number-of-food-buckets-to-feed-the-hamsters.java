class Solution {
    public int minimumBuckets(String hamsters) {
        if(hamsters.equals("H") || hamsters.startsWith("HH") || hamsters.endsWith("HH")||hamsters.contains("HHH")) return -1;
        return count(hamsters,"H")-count(hamsters,"H.H");
    }
    public int count(String h, String pattern) {
        int k = 0;
        for (int i = h.indexOf(pattern); i >= 0; i = h.indexOf(pattern, i + pattern.length()))
            k++;
        return k;

    }
}