class Solution1 {
    public static int findMissing(int[] arr, int n) {
        int sum = n * (n + 1) / 2;
        int actualSum = 0;

        for (int num : arr) {
            actualSum += num;
        }

        return sum - actualSum;
    }

    public static void main(String[] args) {
        int[] arr = {1,2,3,5,6};
        int n = 6;
        System.out.println(findMissing(arr, n));
    }
}