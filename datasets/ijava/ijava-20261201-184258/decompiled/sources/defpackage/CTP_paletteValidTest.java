package defpackage;

/* loaded from: ijava.jar:CTP_paletteValidTest.class */
class CTP_paletteValidTest extends HiddenTest {
    CTP_paletteValidTest() {
    }

    void test_paletteValide_true(Program program) {
        int random = (int) (random() * 10.0d);
        assertTrue(((CTP_paletteValid) program).paletteValid(new char[random], new int[random], new int[random], new int[random]));
    }

    void test_paletteValide_false(Program program) {
        int random = (int) (random() * 10.0d);
        assertFalse(((CTP_paletteValid) program).paletteValid(new char[random], new int[random + 1], new int[random], new int[random]));
    }
}
