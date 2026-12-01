class Solution {
    public boolean isPalindrome(String s) {

        char[] a = s.toLowerCase().toCharArray();
        int i = 0;
        int j = a.length - 1;

        while (i < j) {
            if (!(a[j] >= 'a' && a[j] <= 'z' || a[j] >= '0' && a[j] <= '9')) {
                j--;
                continue;
            }
            if (!(a[i] >= 'a' && a[i] <= 'z' || a[i] >= '0' && a[i] <= '9')) {
                i++;
                continue;
            }

            if (a[i] != a[j]) {
                return false;
            }
            i++;
            j--;
        }

        return true;
    }
}