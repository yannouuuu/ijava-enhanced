package defpackage;

/* loaded from: ijava.jar:CTP_noirGrisBlancTest.class */
class CTP_noirGrisBlancTest extends HiddenTest {
    CTP_noirGrisBlancTest() {
    }

    void test_convert_black(Program program) {
        assertEquals(98, (int) ((CTP_noirGrisBlanc) program).convert(0, 0, 0));
    }

    void test_convert_grey(Program program) {
        assertEquals(103, (int) ((CTP_noirGrisBlanc) program).convert(255, 12, 0));
    }

    void test_convert_white(Program program) {
        assertEquals(119, (int) ((CTP_noirGrisBlanc) program).convert(255, 255, 100));
    }
}
