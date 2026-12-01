package defpackage;

/* loaded from: ijava.jar:CTP_colorsForIndexTest.class */
class CTP_colorsForIndexTest extends HiddenTest {
    int[] RED = {255, 128, 64, 32};
    int[] GREEN = {128, 255, 32, 65};
    int[] BLUE = {32, 64, 128, 256};

    CTP_colorsForIndexTest() {
    }

    void test_colorsForIndex_negatif(Program program) {
        assertArrayEquals(new int[0], ((CTP_colorsForIndex) program).colorsForIndex(this.RED, this.GREEN, this.BLUE, -1));
    }

    void test_colorsForIndex_indice_trop_grand(Program program) {
        assertArrayEquals(new int[0], ((CTP_colorsForIndex) program).colorsForIndex(this.RED, this.GREEN, this.BLUE, length(this.RED) + 1));
    }

    void test_colorsForIndex_indice_valide(Program program) {
        CTP_colorsForIndex cTP_colorsForIndex = (CTP_colorsForIndex) program;
        for (int i = 0; i < length(this.RED); i++) {
            assertArrayEquals(new int[]{this.RED[i], this.GREEN[i], this.BLUE[i]}, cTP_colorsForIndex.colorsForIndex(this.RED, this.GREEN, this.BLUE, i));
        }
    }
}
