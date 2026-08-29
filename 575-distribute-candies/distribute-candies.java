class Solution {
    public int distributeCandies(int[] candyType) {
        Set<Integer> uniqueTypes = new HashSet<>();
        for (int i: candyType) {
            uniqueTypes.add(i);
        }
        return Math.min(uniqueTypes.size(), candyType.length / 2);
    }
}