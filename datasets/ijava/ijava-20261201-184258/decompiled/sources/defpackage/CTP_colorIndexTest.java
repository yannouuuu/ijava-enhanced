package defpackage;

/* loaded from: ijava.jar:CTP_colorIndexTest.class */
class CTP_colorIndexTest extends HiddenTest {
    CTP_colorIndexTest() {
    }

    void test_colorIndex_tableau_vide(Program program) {
        assertEquals(-1, ((CTP_colorIndex) program).colorIndex(new char[0], ' '));
    }

    void test_colorIndex_trouve(Program program) {
        assertEquals(2, ((CTP_colorIndex) program).colorIndex(new char[]{'y', 'u', ' ', 'i', 'z'}, ' '));
    }

    void test_colorIndex_non_trouve(Program program) {
        assertEquals(-1, ((CTP_colorIndex) program).colorIndex(new char[]{'y', 'u', ' ', 'i', 'z'}, 'a'));
    }
}
