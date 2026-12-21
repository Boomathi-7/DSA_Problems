class Solution {
    public int[] twoSum(int[] numbers, int target) {
        int n = numbers.length;
        int[] res = new int[2];
        for (int i = 0; i < n; i++){
            for (int j = i+1; j < n; j++){
                if (numbers[i] + numbers[j] == target){
                    return new int[] {i+1, j+1};
                }
            }
        }
        return new int[] {};
    }
}



// Using Two Pointers approach
class Solution {
    public int[] twoSum(int[] numbers, int target) {
        int n = numbers.length;
        int left = 0;
        int right = n-1;
        while (left < right){
            if (numbers[left] + numbers[right] == target){
                return new int[] {left+1, right+1};
            }
            else if (numbers[left] + numbers[right] > target){
                right--;
            }
            else{
                left++;
            }
        }
        return new int[] {};
    }
}
