public class FloorFinder {

    static int findFloor(int[] arr, int target) {
        int left = 0, right = arr.length - 1;
        int floor = -1;

        while (left <= right) {
            int mid = (left + right) / 2;
            if (arr[mid] <= target) {
                floor = arr[mid];
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        return floor;
    }

    public static void main(String[] args) {
        System.out.println(findFloor(new int[]{1, 2, 4, 6, 6, 8}, 5));
        System.out.println(findFloor(new int[]{1, 2, 4, 6, 6, 8}, 0)); 
    }
}
