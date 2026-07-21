import org.junit.jupiter.api.Test;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class MedianOfSortedArraysTest {
    private void test(List<Long> testArray1, List<Long> testArray2) {
        long expected = MedianSortedArrays.medianSortedArrays(testArray1, testArray2);

        long actual = assertTimeout(Duration.ofSeconds(10),
                () -> MedianOfSortedArrays.medianSortedArrays(testArray1, testArray2),
                "Test of 2 arrays with length of 1000000 and 1000001 exceeded 10 seconds");

        assertEquals(expected, actual,
                (testArray1.size() + testArray2.size() > 100 ? "For Arrays " + Arrays.toString(testArray1.toArray()) + "\n and "
                        + Arrays.toString(testArray2.toArray()) + ";\n" : "") + "Expected median ");
    }

    @Test
    public void testEmpty() {
        test(new ArrayList<Long>(), new ArrayList<Long>());
    }

    @Test
    public void testFirstEmpty() {
        test(new ArrayList<Long>(), new ArrayList<Long>(List.of(new Long[]{1L, 2L, 3L})));
    }

    @Test
    public void testSecondEmpty() {
        test(new ArrayList<Long>(List.of(new Long[]{4L, 5L})), new ArrayList<Long>());
    }

    @Test
    public void firstShorter() {
        test(new ArrayList<Long>(List.of(new Long[]{ 3L, 5L, 7L})), new ArrayList<Long>(List.of(new Long[] { 2L, 4L, 6L, 8L})));
    }

    @Test
    public void secondShorter() {
        test(new ArrayList<Long>(List.of(new Long[] { 1L, 3L, 5L, 7L, 9L})), new ArrayList<Long>(List.of(new Long[] { 2L, 4L, 6L, 8L})));
    }

    @Test
    public void testEvenTotalLengthMedianInLarger() {
        test(new ArrayList<Long>(List.of(new Long[] { 1L, 3L, 5L, 7L, 9L, 11L})), new ArrayList<Long>(List.of(new Long[] { 2L, 4L, 6L, 8L})));
    }

    @Test
    public void testEvenTotalLengthMedianInSmaller() {
        test(new ArrayList<Long>(List.of(new Long[] { 1L, 3L, 5L, 7L, 9L, 11L, 13L})), new ArrayList<Long>(List.of(new Long[] { 2L, 4L, 6L, 8L, 10L})));
    }

    @Test
    public void testWithSameNumber() {
        test(new ArrayList<Long>(List.of(new Long[] { 3L, 3L, 3L, 3L, 3L, 3L, 3L})), new ArrayList<Long>(List.of(new Long[] { 5L, 5L, 5L, 5L, 5L})));
    }

    @Test
    public void testCase1() {
        test(new ArrayList<Long>(List.of(new Long[] { 3L, 3L, 3L, 3L, 3L, 3L, 10L})), new ArrayList<Long>(List.of(new Long[] { 5L, 5L, 5L, 5L, 5L})));
    }

    @Test
    public void testCase2() {
        test(new ArrayList<Long>(List.of(new Long[] { 3L, 3L, 3L, 3L, 3L, 4L, 10L})), new ArrayList<Long>(List.of(new Long[] { 5L, 5L, 5L, 5L, 5L})));
    }

    @Test
    public void testCase3() {
        test(new ArrayList<Long>(List.of(new Long[] { 3L, 3L, 3L, 3L, 3L, 9L, 10L})), new ArrayList<Long>(List.of(new Long[] { 5L, 5L, 5L, 5L, 5L})));
    }

    @Test
    public void testLong() {
        Long [] ar1 = new Long[1000000];
        Long [] ar2 = new Long[1000001];

        for (int i = 0; i < ar1.length; i++)
            ar1[i] = i * 2L;

        for (int j = 0; j < ar2.length; j++)
            ar2[j] = j * 3L;

        List<Long> a = new ArrayList<Long>(List.of(ar1));
        List<Long> b = new ArrayList<Long>(List.of(ar2));

        test(a, b);
    }
}
