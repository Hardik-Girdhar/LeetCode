// class Solution {
//     public int majorityElement(int[] nums) {
//         int n = nums.length;
//         for(int i=0; i<n; i++){
//             int count = 0;
//             for(int j=i; j<n; j++){
//                 if(nums[j] == nums[i]) count++;
//             }
//             if(count > n/2) return nums[i];
//         }   

//         return -1;
//     }
// }


// class Solution {
//     public int majorityElement(int[] nums) {
//         Arrays.sort(nums);
//         return nums[nums.length/2];
//     }
// }


class Solution {
    public int majorityElement(int[] nums) {
        int n = nums.length;
        HashMap<Integer, Integer> map = new HashMap<>();
        
        for(int i=0; i<n; i++){
            map.put(nums[i], map.getOrDefault(nums[i], 0) + 1);
        }

        for(Map.Entry<Integer, Integer> entry : map.entrySet()){
            if(entry.getValue() > n/2) return entry.getKey();
        }

        return -1;
    }
}