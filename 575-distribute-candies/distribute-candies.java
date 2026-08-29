class Solution {
    public int distributeCandies(int[] candyType) {
        Arrays.sort(candyType);
        
        int uniqueCount = 1;
        int maxAllowed = candyType.length / 2;

        for (int i = 1; i < candyType.length && uniqueCount < maxAllowed; i++) {
            if (candyType[i] != candyType[i - 1]) {
                uniqueCount++;
            }
        }

        return uniqueCount;
    }
}