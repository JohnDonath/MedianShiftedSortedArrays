

public static void main(String[] args) {
    int [] odds = new int[] { 1, 3, 5, 7, 9, 11},
            evens = new int[] { 2 , 4, 6, 8};

    System.out.println("Search for even in odd array: " + Arrays.binarySearch(odds, 4));
    System.out.println("Search for odd in even array: " + Arrays.binarySearch(evens, 7));
}