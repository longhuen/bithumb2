package org.spongycastle.crypto.tls;

import java.util.Vector;

/* JADX INFO: loaded from: classes6.dex */
class DTLSReassembler {
    private final byte[] body;
    private Vector missing;
    private final short msg_type;

    private static class Range {
        private int end;
        private int start;

        Range(int i7, int i8) {
            this.start = i7;
            this.end = i8;
        }

        public int getEnd() {
            return this.end;
        }

        public int getStart() {
            return this.start;
        }

        public void setEnd(int i7) {
            this.end = i7;
        }

        public void setStart(int i7) {
            this.start = i7;
        }
    }

    DTLSReassembler(short s7, int i7) {
        Vector vector = new Vector();
        this.missing = vector;
        this.msg_type = s7;
        this.body = new byte[i7];
        vector.addElement(new Range(0, i7));
    }

    void contributeFragment(short s7, int i7, byte[] bArr, int i8, int i9, int i10) {
        int i11 = i9 + i10;
        if (this.msg_type == s7 && this.body.length == i7 && i11 <= i7) {
            int i12 = 0;
            if (i10 == 0) {
                if (i9 == 0 && !this.missing.isEmpty() && ((Range) this.missing.firstElement()).getEnd() == 0) {
                    this.missing.removeElementAt(0);
                    return;
                }
                return;
            }
            while (i12 < this.missing.size()) {
                Range range = (Range) this.missing.elementAt(i12);
                if (range.getStart() >= i11) {
                    return;
                }
                if (range.getEnd() > i9) {
                    int iMax = Math.max(range.getStart(), i9);
                    int iMin = Math.min(range.getEnd(), i11);
                    System.arraycopy(bArr, (i8 + iMax) - i9, this.body, iMax, iMin - iMax);
                    if (iMax != range.getStart()) {
                        if (iMin != range.getEnd()) {
                            i12++;
                            this.missing.insertElementAt(new Range(iMin, range.getEnd()), i12);
                        }
                        range.setEnd(iMax);
                    } else if (iMin == range.getEnd()) {
                        this.missing.removeElementAt(i12);
                        i12--;
                    } else {
                        range.setStart(iMin);
                    }
                }
                i12++;
            }
        }
    }

    byte[] getBodyIfComplete() {
        if (this.missing.isEmpty()) {
            return this.body;
        }
        return null;
    }

    short getMsgType() {
        return this.msg_type;
    }

    void reset() {
        this.missing.removeAllElements();
        this.missing.addElement(new Range(0, this.body.length));
    }
}
