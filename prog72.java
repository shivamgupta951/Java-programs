public class prog72 {
    public static void main(String args[]) {
        int[] arr5 = { 1, 2, 1, 2 };
        System.out.println(majority(arr5));

    }

    public static int majority(int[] nums) {
        int n = nums.length;
        int count = 0;
        int ans = -1;
        for (int i = 0; i < n; i++) {
            if (count == 0) {
                ans = nums[i];
            }
            if (ans == nums[i])
                count++;
            else
                count--;
        }
        count = 0;
        for (int i = 0; i < n; i++) {
            if (nums[i] == ans) {
                count++;
            }
        }
        if (count > n / 2) {
            return ans;
        }
        return -1;
    }
}
