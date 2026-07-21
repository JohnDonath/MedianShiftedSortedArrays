import java.util.Arrays;
import java.util.Collections;
import java.util.List;

class MedianOfShiftedSortedArrays implements MedianSortedArrays {
    private static int getShift(List<Long> array) {
        return 0;
    }

    private static int binarySearchWithShift(List<Long> array, int shift, Long value) {
        return 0;
    }

    public static Long medianSortedArrays(List<Long> array1, List<Long> array2) {
        if ((array1 == null || array1.isEmpty()) && (array2 == null || array2.isEmpty()))
            return 0L;
        else if (array1 == null || array1.isEmpty())
        {
            int midPoint = ((getShift(array2) + array2.size()) / 2) % array2.size() ;
            return array2.get(midPoint);
        }
        else if (array2 == null || array2.isEmpty()) {
            int midPoint = ((getShift(array1) + array1.size()) / 2) % array1.size();
            return array1.get(midPoint);
        }

        List<Long> larger, smaller;
        if (array1.size() > array2.size()) {
            larger = array1;
            smaller = array2;
        } else {
            larger = array2;
            smaller = array1;
        }

        int shiftLarger = getShift(larger);
        int shiftSmaller = getShift(smaller);

        int posMidLarger = (((larger.size() - 1) + shiftLarger) / 2) % larger.size();
        int posMidSmaller = binarySearchWithShift(smaller, shiftSmaller, larger.get(posMidLarger));
        posMidSmaller = posMidSmaller < 0 ? Math.abs(posMidSmaller) - 1
                : posMidSmaller;
        int posTotal = (posMidLarger + larger.size() - shiftLarger) % larger.size()
                     + (posMidSmaller + smaller.size() - shiftSmaller) % smaller.size();

        int lengthTotal = smaller.size() + larger.size();
        int posLargerMin = 0, posLargerMax = larger.size();

        while (posTotal != (lengthTotal - 1) / 2
                && posLargerMin < posLargerMax - 1) {
            if (posTotal < (lengthTotal - 1) / 2) {
                posLargerMin = posMidLarger + 1;
            }
            else { // (posTotal > (lengthTotal - 1) / 2)
                posLargerMax = posMidLarger;
            }
            posMidLarger = (posLargerMin + posLargerMax - 1) / 2;
            posMidSmaller = binarySearchWithShift(smaller, shiftSmaller, larger.get(posMidLarger));
            posMidSmaller = posMidSmaller < 0 ? Math.abs(posMidSmaller) - 1
                    : posMidSmaller;
            posTotal = posMidLarger + posMidSmaller;
        }

        if (posTotal == (lengthTotal - 1) / 2) {
            return Math.min(smaller.get(posMidSmaller), larger.get(posMidLarger));
        }

        return Math.max(smaller.get(posMidSmaller), larger.get(posMidLarger));
    }
}

public class MedianOfSortedArrays implements MedianSortedArrays {
    // Returns the Median of two sorted arrays, no bit shifting
    public static Long medianSortedArrays(List<Long> array1, List<Long> array2) {
        if ((array1 == null || array1.isEmpty()) && (array2 == null || array2.isEmpty()))
            return 0L;
        else if (array1 == null || array1.isEmpty())
            return array2.get(array2.size() / 2);
        else if (array2 == null || array2.isEmpty())
            return array1.get(array1.size() / 2);

        List<Long> larger, smaller;
        if (array1.size() > array2.size()) {
            larger = array1;
            smaller = array2;
        } else {
            larger = array2;
            smaller = array1;
        }

        int posMidLarger = (larger.size() - 1) / 2;
        int posMidSmaller = Collections.binarySearch(smaller, larger.get(posMidLarger));
        posMidSmaller = posMidSmaller < 0 ? Math.abs(posMidSmaller) - 1
                                          : posMidSmaller;
        int posTotal = posMidLarger + posMidSmaller;

        int lengthTotal = smaller.size() + larger.size();
        int posLargerMin = 0, posLargerMax = larger.size();

        while (posTotal != (lengthTotal - 1) / 2
             && posLargerMin < posLargerMax - 1) {
            if (posTotal < (lengthTotal - 1) / 2) {
                posLargerMin = posMidLarger + 1;
            }
            else { // (posTotal > (lengthTotal - 1) / 2)
                posLargerMax = posMidLarger;
            }
            posMidLarger = (posLargerMin + posLargerMax - 1) / 2;
            posMidSmaller = Collections.binarySearch(smaller, larger.get(posMidLarger));
            posMidSmaller = posMidSmaller < 0 ? Math.abs(posMidSmaller) - 1
                                              : posMidSmaller;
            posTotal = posMidLarger + posMidSmaller;
        }

        if (posTotal == (lengthTotal - 1) / 2) {
            return Math.min(smaller.get(posMidSmaller), larger.get(posMidLarger));
        }

        return Math.max(smaller.get(posMidSmaller), larger.get(posMidLarger));
    }

}

interface MedianSortedArrays {
    // Brute force implementation
    public static Long medianSortedArrays(List<Long> array1, List<Long> array2) {
        if ((array1 == null || array1.isEmpty()) && (array2 == null || array2.isEmpty()))
            return 0L;
        else if (array1 == null || array1.isEmpty())
            return array2.get(array2.size() / 2);
        else if (array2 == null || array2.isEmpty())
            return array1.get(array1.size() / 2);
        int i = 0, j = 0;
        long median = 0;
        for (int k = 0; k < (array1.size() + array2.size() + 1) / 2; k++) {
            if (i == array1.size()) {
                median = array2.get(j++);
            } else if (j == array2.size()) {
                median = array1.get(i++);
            } else {
                if (array1.get(i) < array2.get(j))
                    median = array1.get(i++);
                else
                    median = array2.get(j++);
            }
        }

        return median;
    }
}
