import junit.framework.TestCase;

public class NumArrayUtilsTest extends TestCase {

    public void test1() {
        Integer[] arr = new Integer[]{1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        int max = NumArrayUtils.countMax(arr);
        assertEquals(10, max);
    }

}