class Solution {
    public int[] intersection(int[] nums1, int[] nums2) {
        ArrayList<Integer> al = new ArrayList<>();
        HashSet<Integer> set = new HashSet<>();
        for(int i=0 ; i<nums1.length ; i++){
            set.add(nums1[i]);
        }

        int count=0;

        for(int i=0 ; i<nums2.length ;i++){
            if(set.contains(nums2[i])){
                count++;
                al.add(nums2[i]);
                set.remove(nums2[i]);
            }
        }

        int result[] = new int[al.size()];
        for(int i=0 ;i < al.size(); i++){
            result[i] = al.get(i);
        }

        return result;
    }
}