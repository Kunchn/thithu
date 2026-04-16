package vn.fpoly.thithu.MyUtils;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

class ArrayUtilTest {

//Tính tổng cho mảng
    @Test
    void tinhTong() {
        ArrayList<Integer> myList = new ArrayList<>();
        myList.add(10);
        myList.add(20);
        myList.add(30);

        int result = ArrayUtil.add(myList);
        Assertions.assertEquals(60, result);
    }
}