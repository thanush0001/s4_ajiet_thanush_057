public class Main {
    public static void main(String[] args) {
        int[] arr = {10, 45, 78, 23, 99, 12};
        int smallest = arr[0];
        for(int i = 1; i < arr.length; i++) {
            if(arr[i] < smallest) {
                smallest = arr[i];
            }
        }
        System.out.println("Smallest element is: " + smallest);
    }
}
