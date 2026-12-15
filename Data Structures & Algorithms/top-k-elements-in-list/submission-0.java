class Solution {
    public int[] topKFrequent(int[] nums, int k) {
    int n = nums.length;
    ArrayList<Integer> result =new ArrayList<>();
    List<Integer>[] buckets = new List[n+1];
    HashMap<Integer,Integer> freqmap = new HashMap<>();
    for(int i = 0;i<nums.length;i++){
        freqmap.put(nums[i],freqmap.getOrDefault(nums[i],0)+1);
    }
    for (int i = 0; i <= n; i++) {
    buckets[i] = new ArrayList<>();
    }
    for(Map.Entry<Integer,Integer>entry:freqmap.entrySet()){
        int freq =entry.getValue();
        buckets[freq].add(entry.getKey());

    }
    for (int i = n; i >= 1 && result.size() < k; i--) {
    if (!buckets[i].isEmpty()) {
        result.addAll(buckets[i]);
    }
    }
    int[] ans = new int[k];
        for (int i = 0; i < k; i++) {
            ans[i] = result.get(i);
    }
    return ans;
    }
}
