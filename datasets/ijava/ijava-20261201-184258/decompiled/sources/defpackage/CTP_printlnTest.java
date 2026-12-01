package defpackage;

import ijava2.clitools.StudentInteractionSequence;

/* loaded from: ijava.jar:CTP_printlnTest.class */
class CTP_printlnTest extends HiddenTest {
    CTP_printlnTest() {
    }

    void test_println(Program program) {
        expectOutput(program, StudentInteractionSequence.OutputCondition.is("R (255,0,0)\nG (0,255,0)\nB (0,0,255)\n"));
        ((CTP_println) program).println(new char[]{'R', 'G', 'B'}, new int[]{255, 0, 0}, new int[]{0, 255, 0}, new int[]{0, 0, 255});
    }
}
