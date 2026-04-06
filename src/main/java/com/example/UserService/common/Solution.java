package com.example.UserService.common;

public class Solution {
    public static void main(String[] args) {
        Solution solution = new Solution();
        solution.findTagetValue(new int[]{3, 3}, 6);
        solution.reverseVowels("IceCreAm");
        System.out.println("solution : " + solution.reverseVowels("IceCreAm"));

    }

    private void findTagetValue(int[] ints, int target) {
        int nums = ints.length - 1;
        for (int i = 0; i <= nums; i++) {
            for (int j = i + 1; j <= nums; j++) {
                if (ints[i] + ints[j] == target) {
                    System.out.println("[" + i + "," + j + "]");
                }
            }
        }
    }


//    Input: s = "IceCreAm"
//    Output: "AceCreIm"
//    Explanation:
//    The vowels in s are ['I', 'e', 'e', 'A']. On reversing the vowels, s becomes "AceCreIm".
public String reverseVowels(String s) {

    char[] arr = s.toCharArray();
    String vowels = "aeiouAEIOU";

    int left = 0;
    int right = arr.length - 1;

    while (left < right) {

        while (left < right && vowels.indexOf(arr[left]) == -1) {
            left++;
        }

        while (left < right && vowels.indexOf(arr[right]) == -1) {
            right--;
        }

        // swap vowels
        char temp = arr[left];
        arr[left] = arr[right];
        arr[right] = temp;

        left++;
        right--;
    }

    return new String(arr);
}



}


