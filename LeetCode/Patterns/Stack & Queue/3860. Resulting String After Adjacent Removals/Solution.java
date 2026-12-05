class Solution {
    public String resultingString(String s) {
        int len = s.length();
        char[] arr = s.toCharArray();

        int left = 0;

        for (int right = 0; right < len; right++) {

            if (left > 0 &&
                (Math.abs(arr[left - 1] - arr[right]) == 1 ||
                 Math.abs(arr[left - 1] - arr[right]) == 25)) {

                left--;
            } 
            else {
                arr[left] = arr[right];
                left++;
            }
        }

        return new String(arr, 0, left);
    }
}