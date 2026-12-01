package defpackage;

/* loaded from: ijava.jar:CTP_saturateTest.class */
class CTP_saturateTest extends HiddenTest {
    CTP_saturateTest() {
    }

    void test_saturate_zero(Program program) {
        int[] iArr = {32, 255, 128};
        int[] iArr2 = {128, 32, 255};
        int[] iArr3 = {255, 128, 32};
        ((CTP_saturate) program).saturate(0, iArr, iArr2, iArr3);
        assertArrayEquals(new int[]{0, 0, 0}, iArr);
        assertArrayEquals(new int[]{0, 0, 0}, iArr2);
        assertArrayEquals(new int[]{0, 0, 0}, iArr3);
    }

    void test_saturate_200(Program program) {
        int[] iArr = {32, 255, 128};
        int[] iArr2 = {128, 32, 255};
        int[] iArr3 = {255, 128, 32};
        ((CTP_saturate) program).saturate(200, iArr, iArr2, iArr3);
        assertArrayEquals(new int[]{32, 200, 128}, iArr);
        assertArrayEquals(new int[]{128, 32, 200}, iArr2);
        assertArrayEquals(new int[]{200, 128, 32}, iArr3);
    }
}
