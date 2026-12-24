class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> count = new HashMap<>();
        for (int n : nums) {
            count.put(n, count.getOrDefault(n, 0) + 1);
        }

        int[] result = new int[k];

        for (int i = 0; i < k; i++) {
            int bestNum = 0;
            int bestFreq = -1;

            for (Map.Entry<Integer, Integer> e : count.entrySet()) {
                int num = e.getKey();
                int freq = e.getValue();

                if (bestFreq < freq) {
                    bestFreq = freq;
                    bestNum = num;
                }
            }
            result[i] = bestNum;
            count.remove(bestNum);
        }
        return result;
    }
}
