package vn.fpoly.thithu.MyUtils;

import java.util.ArrayList;

public class ArrayUtil {
    //tính tổng cho mảng
    public static int add(ArrayList<Integer> numbers) {
        int sum = 0;
        for (int num : numbers) {
            sum += num;
        }
        return sum;
    }
}
