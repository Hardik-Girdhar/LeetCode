// class Solution {
//     public int majorityElement(int[] nums) {
//         int n = nums.length;
//         for(int i=0; i<n; i++){
//             int count = 0;
//             for(int j=0; j<n; j++){
//                 if(nums[i] == nums[j]) count++; 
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
        HashMap<Integer, Integer> map = new HashMap<>();
        for(int num : nums){
            map.put(num, map.getOrDefault(num, 0) + 1);
        }

        for(Map.Entry<Integer, Integer> entry : map.entrySet()){
            if(entry.getValue() > nums.length/2) return entry.getKey();
        }


        return 0;
    }
}



// class Solution {
//     public int majorityElement(int[] nums) {
//         int count = 0;
//         int ele = -1;
//         int n = nums.length;

//         for(int num : nums){
//             if(ele == num){
//                 count++;
//             }
//             else if(count == 0){
//                 count = 1;
//                 ele = num;
//             }
//             else{
//                 count--;
//             }
//         }

//         return ele;
//     }
// }