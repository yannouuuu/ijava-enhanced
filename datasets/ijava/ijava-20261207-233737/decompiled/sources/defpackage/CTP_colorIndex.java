package defpackage;

/* loaded from: ijava.jar:CTP_colorIndex.class */
class CTP_colorIndex extends Program {
    CTP_colorIndex() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int colorIndex(char[] cArr, char c) {
        int i = 0;
        while (i < length(cArr) && cArr[i] != c) {
            i++;
        }
        if (i == length(cArr)) {
            i = -1;
        }
        return i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // defpackage.Program
    public void algorithm() {
    }
}
