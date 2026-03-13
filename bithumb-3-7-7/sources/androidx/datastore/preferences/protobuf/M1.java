package androidx.datastore.preferences.protobuf;

import com.raonsecure.oms.asm.api.dialog.samsungpass.SPassError;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
final class M1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final b f20573a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final long f20574b = -9187201950435737472L;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final int f20575c = 3;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f20576d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f20577e = -1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int f20578f = 16;

    private static class a {
        private a() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static void h(byte b7, byte b8, byte b9, byte b10, char[] cArr, int i7) throws InvalidProtocolBufferException {
            if (m(b8) || (((b7 << 28) + (b8 + 112)) >> 30) != 0 || m(b9) || m(b10)) {
                throw InvalidProtocolBufferException.d();
            }
            int iR = ((b7 & 7) << 18) | (r(b8) << 12) | (r(b9) << 6) | r(b10);
            cArr[i7] = l(iR);
            cArr[i7 + 1] = q(iR);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static void i(byte b7, char[] cArr, int i7) {
            cArr[i7] = (char) b7;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static void j(byte b7, byte b8, byte b9, char[] cArr, int i7) throws InvalidProtocolBufferException {
            if (m(b8) || ((b7 == -32 && b8 < -96) || ((b7 == -19 && b8 >= -96) || m(b9)))) {
                throw InvalidProtocolBufferException.d();
            }
            cArr[i7] = (char) (((b7 & 15) << 12) | (r(b8) << 6) | r(b9));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static void k(byte b7, byte b8, char[] cArr, int i7) throws InvalidProtocolBufferException {
            if (b7 < -62 || m(b8)) {
                throw InvalidProtocolBufferException.d();
            }
            cArr[i7] = (char) (((b7 & 31) << 6) | r(b8));
        }

        private static char l(int i7) {
            return (char) ((i7 >>> 10) + okio.k0.f150824d);
        }

        private static boolean m(byte b7) {
            return b7 > -65;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static boolean n(byte b7) {
            return b7 >= 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static boolean o(byte b7) {
            return b7 < -16;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static boolean p(byte b7) {
            return b7 < -32;
        }

        private static char q(int i7) {
            return (char) ((i7 & SPassError.SAMSUNGACCOUNT_FAIL) + okio.k0.f150825e);
        }

        private static int r(byte b7) {
            return b7 & okio.k0.f150821a;
        }
    }

    static abstract class b {
        b() {
        }

        private static int m(ByteBuffer byteBuffer, int i7, int i8) {
            int iM = i7 + M1.m(byteBuffer, i7, i8);
            while (iM < i8) {
                int i9 = iM + 1;
                byte b7 = byteBuffer.get(iM);
                if (b7 >= 0) {
                    iM = i9;
                } else if (b7 < -32) {
                    if (i9 >= i8) {
                        return b7;
                    }
                    if (b7 < -62 || byteBuffer.get(i9) > -65) {
                        return -1;
                    }
                    iM += 2;
                } else {
                    if (b7 >= -16) {
                        if (i9 >= i8 - 2) {
                            return M1.q(byteBuffer, b7, i9, i8 - i9);
                        }
                        int i10 = iM + 2;
                        byte b8 = byteBuffer.get(i9);
                        if (b8 <= -65 && (((b7 << 28) + (b8 + 112)) >> 30) == 0) {
                            int i11 = iM + 3;
                            if (byteBuffer.get(i10) <= -65) {
                                iM += 4;
                                if (byteBuffer.get(i11) > -65) {
                                }
                            }
                        }
                        return -1;
                    }
                    if (i9 >= i8 - 1) {
                        return M1.q(byteBuffer, b7, i9, i8 - i9);
                    }
                    int i12 = iM + 2;
                    byte b9 = byteBuffer.get(i9);
                    if (b9 > -65 || ((b7 == -32 && b9 < -96) || ((b7 == -19 && b9 >= -96) || byteBuffer.get(i12) > -65))) {
                        return -1;
                    }
                    iM += 3;
                }
            }
            return 0;
        }

        final String a(ByteBuffer byteBuffer, int i7, int i8) throws InvalidProtocolBufferException {
            if (byteBuffer.hasArray()) {
                return b(byteBuffer.array(), byteBuffer.arrayOffset() + i7, i8);
            }
            return byteBuffer.isDirect() ? d(byteBuffer, i7, i8) : c(byteBuffer, i7, i8);
        }

        abstract String b(byte[] bArr, int i7, int i8) throws InvalidProtocolBufferException;

        final String c(ByteBuffer byteBuffer, int i7, int i8) throws InvalidProtocolBufferException {
            if ((i7 | i8 | ((byteBuffer.limit() - i7) - i8)) < 0) {
                throw new ArrayIndexOutOfBoundsException(String.format("buffer limit=%d, index=%d, limit=%d", Integer.valueOf(byteBuffer.limit()), Integer.valueOf(i7), Integer.valueOf(i8)));
            }
            int i9 = i7 + i8;
            char[] cArr = new char[i8];
            int i10 = 0;
            while (i7 < i9) {
                byte b7 = byteBuffer.get(i7);
                if (!a.n(b7)) {
                    break;
                }
                i7++;
                a.i(b7, cArr, i10);
                i10++;
            }
            int i11 = i10;
            while (i7 < i9) {
                int i12 = i7 + 1;
                byte b8 = byteBuffer.get(i7);
                if (a.n(b8)) {
                    int i13 = i11 + 1;
                    a.i(b8, cArr, i11);
                    while (i12 < i9) {
                        byte b9 = byteBuffer.get(i12);
                        if (!a.n(b9)) {
                            break;
                        }
                        i12++;
                        a.i(b9, cArr, i13);
                        i13++;
                    }
                    i11 = i13;
                    i7 = i12;
                } else if (a.p(b8)) {
                    if (i12 >= i9) {
                        throw InvalidProtocolBufferException.d();
                    }
                    i7 += 2;
                    a.k(b8, byteBuffer.get(i12), cArr, i11);
                    i11++;
                } else if (a.o(b8)) {
                    if (i12 >= i9 - 1) {
                        throw InvalidProtocolBufferException.d();
                    }
                    int i14 = i7 + 2;
                    i7 += 3;
                    a.j(b8, byteBuffer.get(i12), byteBuffer.get(i14), cArr, i11);
                    i11++;
                } else {
                    if (i12 >= i9 - 2) {
                        throw InvalidProtocolBufferException.d();
                    }
                    byte b10 = byteBuffer.get(i12);
                    int i15 = i7 + 3;
                    byte b11 = byteBuffer.get(i7 + 2);
                    i7 += 4;
                    a.h(b8, b10, b11, byteBuffer.get(i15), cArr, i11);
                    i11 += 2;
                }
            }
            return new String(cArr, 0, i11);
        }

        abstract String d(ByteBuffer byteBuffer, int i7, int i8) throws InvalidProtocolBufferException;

        abstract int e(CharSequence charSequence, byte[] bArr, int i7, int i8);

        final void f(CharSequence charSequence, ByteBuffer byteBuffer) {
            if (byteBuffer.hasArray()) {
                int iArrayOffset = byteBuffer.arrayOffset();
                byteBuffer.position(M1.i(charSequence, byteBuffer.array(), byteBuffer.position() + iArrayOffset, byteBuffer.remaining()) - iArrayOffset);
            } else if (byteBuffer.isDirect()) {
                h(charSequence, byteBuffer);
            } else {
                g(charSequence, byteBuffer);
            }
        }

        final void g(CharSequence charSequence, ByteBuffer byteBuffer) {
            int i7;
            int length = charSequence.length();
            int iPosition = byteBuffer.position();
            int i8 = 0;
            while (i8 < length) {
                try {
                    char cCharAt = charSequence.charAt(i8);
                    if (cCharAt >= 128) {
                        break;
                    }
                    byteBuffer.put(iPosition + i8, (byte) cCharAt);
                    i8++;
                } catch (IndexOutOfBoundsException unused) {
                    throw new ArrayIndexOutOfBoundsException("Failed writing " + charSequence.charAt(i8) + " at index " + (byteBuffer.position() + Math.max(i8, (iPosition - byteBuffer.position()) + 1)));
                }
            }
            if (i8 == length) {
                byteBuffer.position(iPosition + i8);
                return;
            }
            iPosition += i8;
            while (i8 < length) {
                char cCharAt2 = charSequence.charAt(i8);
                if (cCharAt2 < 128) {
                    byteBuffer.put(iPosition, (byte) cCharAt2);
                } else if (cCharAt2 < 2048) {
                    int i9 = iPosition + 1;
                    try {
                        byteBuffer.put(iPosition, (byte) ((cCharAt2 >>> 6) | 192));
                        byteBuffer.put(i9, (byte) ((cCharAt2 & '?') | 128));
                        iPosition = i9;
                    } catch (IndexOutOfBoundsException unused2) {
                        iPosition = i9;
                        throw new ArrayIndexOutOfBoundsException("Failed writing " + charSequence.charAt(i8) + " at index " + (byteBuffer.position() + Math.max(i8, (iPosition - byteBuffer.position()) + 1)));
                    }
                } else {
                    if (cCharAt2 >= 55296 && 57343 >= cCharAt2) {
                        int i10 = i8 + 1;
                        if (i10 != length) {
                            try {
                                char cCharAt3 = charSequence.charAt(i10);
                                if (Character.isSurrogatePair(cCharAt2, cCharAt3)) {
                                    int codePoint = Character.toCodePoint(cCharAt2, cCharAt3);
                                    int i11 = iPosition + 1;
                                    try {
                                        byteBuffer.put(iPosition, (byte) ((codePoint >>> 18) | 240));
                                        i7 = iPosition + 2;
                                    } catch (IndexOutOfBoundsException unused3) {
                                        iPosition = i11;
                                        i8 = i10;
                                        throw new ArrayIndexOutOfBoundsException("Failed writing " + charSequence.charAt(i8) + " at index " + (byteBuffer.position() + Math.max(i8, (iPosition - byteBuffer.position()) + 1)));
                                    }
                                    try {
                                        byteBuffer.put(i11, (byte) (((codePoint >>> 12) & 63) | 128));
                                        iPosition += 3;
                                        byteBuffer.put(i7, (byte) (((codePoint >>> 6) & 63) | 128));
                                        byteBuffer.put(iPosition, (byte) ((codePoint & 63) | 128));
                                        i8 = i10;
                                    } catch (IndexOutOfBoundsException unused4) {
                                        i8 = i10;
                                        iPosition = i7;
                                        throw new ArrayIndexOutOfBoundsException("Failed writing " + charSequence.charAt(i8) + " at index " + (byteBuffer.position() + Math.max(i8, (iPosition - byteBuffer.position()) + 1)));
                                    }
                                } else {
                                    i8 = i10;
                                }
                            } catch (IndexOutOfBoundsException unused5) {
                            }
                        }
                        throw new d(i8, length);
                    }
                    int i12 = iPosition + 1;
                    byteBuffer.put(iPosition, (byte) ((cCharAt2 >>> '\f') | 224));
                    iPosition += 2;
                    byteBuffer.put(i12, (byte) (((cCharAt2 >>> 6) & 63) | 128));
                    byteBuffer.put(iPosition, (byte) ((cCharAt2 & '?') | 128));
                }
                i8++;
                iPosition++;
            }
            byteBuffer.position(iPosition);
        }

        abstract void h(CharSequence charSequence, ByteBuffer byteBuffer);

        final boolean i(ByteBuffer byteBuffer, int i7, int i8) {
            return k(0, byteBuffer, i7, i8) == 0;
        }

        final boolean j(byte[] bArr, int i7, int i8) {
            return l(0, bArr, i7, i8) == 0;
        }

        final int k(int i7, ByteBuffer byteBuffer, int i8, int i9) {
            if (!byteBuffer.hasArray()) {
                return byteBuffer.isDirect() ? o(i7, byteBuffer, i8, i9) : n(i7, byteBuffer, i8, i9);
            }
            int iArrayOffset = byteBuffer.arrayOffset();
            return l(i7, byteBuffer.array(), i8 + iArrayOffset, iArrayOffset + i9);
        }

        abstract int l(int i7, byte[] bArr, int i8, int i9);

        /* JADX WARN: Code restructure failed: missing block: B:10:0x0017, code lost:
        
            if (r8.get(r9) > (-65)) goto L13;
         */
        /* JADX WARN: Code restructure failed: missing block: B:31:0x004c, code lost:
        
            if (r8.get(r9) > (-65)) goto L32;
         */
        /* JADX WARN: Code restructure failed: missing block: B:52:0x008f, code lost:
        
            if (r8.get(r7) > (-65)) goto L53;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        final int n(int r7, java.nio.ByteBuffer r8, int r9, int r10) {
            /*
                r6 = this;
                if (r7 == 0) goto L92
                if (r9 < r10) goto L5
                return r7
            L5:
                byte r0 = (byte) r7
                r1 = -32
                r2 = -1
                r3 = -65
                if (r0 >= r1) goto L1e
                r7 = -62
                if (r0 < r7) goto L1d
                int r7 = r9 + 1
                byte r9 = r8.get(r9)
                if (r9 <= r3) goto L1a
                goto L1d
            L1a:
                r9 = r7
                goto L92
            L1d:
                return r2
            L1e:
                r4 = -16
                if (r0 >= r4) goto L4f
                int r7 = r7 >> 8
                int r7 = ~r7
                byte r7 = (byte) r7
                if (r7 != 0) goto L38
                int r7 = r9 + 1
                byte r9 = r8.get(r9)
                if (r7 < r10) goto L35
                int r7 = androidx.datastore.preferences.protobuf.M1.a(r0, r9)
                return r7
            L35:
                r5 = r9
                r9 = r7
                r7 = r5
            L38:
                if (r7 > r3) goto L4e
                r4 = -96
                if (r0 != r1) goto L40
                if (r7 < r4) goto L4e
            L40:
                r1 = -19
                if (r0 != r1) goto L46
                if (r7 >= r4) goto L4e
            L46:
                int r7 = r9 + 1
                byte r9 = r8.get(r9)
                if (r9 <= r3) goto L1a
            L4e:
                return r2
            L4f:
                int r1 = r7 >> 8
                int r1 = ~r1
                byte r1 = (byte) r1
                if (r1 != 0) goto L64
                int r7 = r9 + 1
                byte r1 = r8.get(r9)
                if (r7 < r10) goto L62
                int r7 = androidx.datastore.preferences.protobuf.M1.a(r0, r1)
                return r7
            L62:
                r9 = 0
                goto L6a
            L64:
                int r7 = r7 >> 16
                byte r7 = (byte) r7
                r5 = r9
                r9 = r7
                r7 = r5
            L6a:
                if (r9 != 0) goto L7c
                int r9 = r7 + 1
                byte r7 = r8.get(r7)
                if (r9 < r10) goto L79
                int r7 = androidx.datastore.preferences.protobuf.M1.b(r0, r1, r7)
                return r7
            L79:
                r5 = r9
                r9 = r7
                r7 = r5
            L7c:
                if (r1 > r3) goto L91
                int r0 = r0 << 28
                int r1 = r1 + 112
                int r0 = r0 + r1
                int r0 = r0 >> 30
                if (r0 != 0) goto L91
                if (r9 > r3) goto L91
                int r9 = r7 + 1
                byte r7 = r8.get(r7)
                if (r7 <= r3) goto L92
            L91:
                return r2
            L92:
                int r7 = m(r8, r9, r10)
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.M1.b.n(int, java.nio.ByteBuffer, int, int):int");
        }

        abstract int o(int i7, ByteBuffer byteBuffer, int i8, int i9);
    }

    static final class c extends b {
        c() {
        }

        private static int p(byte[] bArr, int i7, int i8) {
            while (i7 < i8 && bArr[i7] >= 0) {
                i7++;
            }
            if (i7 >= i8) {
                return 0;
            }
            return q(bArr, i7, i8);
        }

        private static int q(byte[] bArr, int i7, int i8) {
            while (i7 < i8) {
                int i9 = i7 + 1;
                byte b7 = bArr[i7];
                if (b7 < 0) {
                    if (b7 < -32) {
                        if (i9 >= i8) {
                            return b7;
                        }
                        if (b7 >= -62) {
                            i7 += 2;
                            if (bArr[i9] > -65) {
                            }
                        }
                        return -1;
                    }
                    if (b7 >= -16) {
                        if (i9 >= i8 - 2) {
                            return M1.r(bArr, i9, i8);
                        }
                        int i10 = i7 + 2;
                        byte b8 = bArr[i9];
                        if (b8 <= -65 && (((b7 << 28) + (b8 + 112)) >> 30) == 0) {
                            int i11 = i7 + 3;
                            if (bArr[i10] <= -65) {
                                i7 += 4;
                                if (bArr[i11] > -65) {
                                }
                            }
                        }
                        return -1;
                    }
                    if (i9 >= i8 - 1) {
                        return M1.r(bArr, i9, i8);
                    }
                    int i12 = i7 + 2;
                    byte b9 = bArr[i9];
                    if (b9 <= -65 && ((b7 != -32 || b9 >= -96) && (b7 != -19 || b9 < -96))) {
                        i7 += 3;
                        if (bArr[i12] > -65) {
                        }
                    }
                    return -1;
                }
                i7 = i9;
            }
            return 0;
        }

        @Override // androidx.datastore.preferences.protobuf.M1.b
        String b(byte[] bArr, int i7, int i8) throws InvalidProtocolBufferException {
            if ((i7 | i8 | ((bArr.length - i7) - i8)) < 0) {
                throw new ArrayIndexOutOfBoundsException(String.format("buffer length=%d, index=%d, size=%d", Integer.valueOf(bArr.length), Integer.valueOf(i7), Integer.valueOf(i8)));
            }
            int i9 = i7 + i8;
            char[] cArr = new char[i8];
            int i10 = 0;
            while (i7 < i9) {
                byte b7 = bArr[i7];
                if (!a.n(b7)) {
                    break;
                }
                i7++;
                a.i(b7, cArr, i10);
                i10++;
            }
            int i11 = i10;
            while (i7 < i9) {
                int i12 = i7 + 1;
                byte b8 = bArr[i7];
                if (a.n(b8)) {
                    int i13 = i11 + 1;
                    a.i(b8, cArr, i11);
                    while (i12 < i9) {
                        byte b9 = bArr[i12];
                        if (!a.n(b9)) {
                            break;
                        }
                        i12++;
                        a.i(b9, cArr, i13);
                        i13++;
                    }
                    i11 = i13;
                    i7 = i12;
                } else if (a.p(b8)) {
                    if (i12 >= i9) {
                        throw InvalidProtocolBufferException.d();
                    }
                    i7 += 2;
                    a.k(b8, bArr[i12], cArr, i11);
                    i11++;
                } else if (a.o(b8)) {
                    if (i12 >= i9 - 1) {
                        throw InvalidProtocolBufferException.d();
                    }
                    int i14 = i7 + 2;
                    i7 += 3;
                    a.j(b8, bArr[i12], bArr[i14], cArr, i11);
                    i11++;
                } else {
                    if (i12 >= i9 - 2) {
                        throw InvalidProtocolBufferException.d();
                    }
                    byte b10 = bArr[i12];
                    int i15 = i7 + 3;
                    byte b11 = bArr[i7 + 2];
                    i7 += 4;
                    a.h(b8, b10, b11, bArr[i15], cArr, i11);
                    i11 += 2;
                }
            }
            return new String(cArr, 0, i11);
        }

        @Override // androidx.datastore.preferences.protobuf.M1.b
        String d(ByteBuffer byteBuffer, int i7, int i8) throws InvalidProtocolBufferException {
            return c(byteBuffer, i7, i8);
        }

        @Override // androidx.datastore.preferences.protobuf.M1.b
        int e(CharSequence charSequence, byte[] bArr, int i7, int i8) {
            int i9;
            int i10;
            char cCharAt;
            int length = charSequence.length();
            int i11 = i8 + i7;
            int i12 = 0;
            while (i12 < length && (i10 = i12 + i7) < i11 && (cCharAt = charSequence.charAt(i12)) < 128) {
                bArr[i10] = (byte) cCharAt;
                i12++;
            }
            if (i12 == length) {
                return i7 + length;
            }
            int i13 = i7 + i12;
            while (i12 < length) {
                char cCharAt2 = charSequence.charAt(i12);
                if (cCharAt2 < 128 && i13 < i11) {
                    bArr[i13] = (byte) cCharAt2;
                    i13++;
                } else if (cCharAt2 < 2048 && i13 <= i11 - 2) {
                    int i14 = i13 + 1;
                    bArr[i13] = (byte) ((cCharAt2 >>> 6) | 960);
                    i13 += 2;
                    bArr[i14] = (byte) ((cCharAt2 & '?') | 128);
                } else {
                    if ((cCharAt2 >= 55296 && 57343 >= cCharAt2) || i13 > i11 - 3) {
                        if (i13 > i11 - 4) {
                            if (55296 <= cCharAt2 && cCharAt2 <= 57343 && ((i9 = i12 + 1) == charSequence.length() || !Character.isSurrogatePair(cCharAt2, charSequence.charAt(i9)))) {
                                throw new d(i12, length);
                            }
                            throw new ArrayIndexOutOfBoundsException("Failed writing " + cCharAt2 + " at index " + i13);
                        }
                        int i15 = i12 + 1;
                        if (i15 != charSequence.length()) {
                            char cCharAt3 = charSequence.charAt(i15);
                            if (Character.isSurrogatePair(cCharAt2, cCharAt3)) {
                                int codePoint = Character.toCodePoint(cCharAt2, cCharAt3);
                                bArr[i13] = (byte) ((codePoint >>> 18) | 240);
                                bArr[i13 + 1] = (byte) (((codePoint >>> 12) & 63) | 128);
                                int i16 = i13 + 3;
                                bArr[i13 + 2] = (byte) (((codePoint >>> 6) & 63) | 128);
                                i13 += 4;
                                bArr[i16] = (byte) ((codePoint & 63) | 128);
                                i12 = i15;
                            } else {
                                i12 = i15;
                            }
                        }
                        throw new d(i12 - 1, length);
                    }
                    bArr[i13] = (byte) ((cCharAt2 >>> '\f') | 480);
                    int i17 = i13 + 2;
                    bArr[i13 + 1] = (byte) (((cCharAt2 >>> 6) & 63) | 128);
                    i13 += 3;
                    bArr[i17] = (byte) ((cCharAt2 & '?') | 128);
                }
                i12++;
            }
            return i13;
        }

        @Override // androidx.datastore.preferences.protobuf.M1.b
        void h(CharSequence charSequence, ByteBuffer byteBuffer) {
            g(charSequence, byteBuffer);
        }

        /* JADX WARN: Code restructure failed: missing block: B:10:0x0015, code lost:
        
            if (r8[r9] > (-65)) goto L13;
         */
        /* JADX WARN: Code restructure failed: missing block: B:31:0x0046, code lost:
        
            if (r8[r9] > (-65)) goto L32;
         */
        /* JADX WARN: Code restructure failed: missing block: B:52:0x0083, code lost:
        
            if (r8[r7] > (-65)) goto L53;
         */
        @Override // androidx.datastore.preferences.protobuf.M1.b
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        int l(int r7, byte[] r8, int r9, int r10) {
            /*
                r6 = this;
                if (r7 == 0) goto L86
                if (r9 < r10) goto L5
                return r7
            L5:
                byte r0 = (byte) r7
                r1 = -32
                r2 = -1
                r3 = -65
                if (r0 >= r1) goto L1c
                r7 = -62
                if (r0 < r7) goto L1b
                int r7 = r9 + 1
                r9 = r8[r9]
                if (r9 <= r3) goto L18
                goto L1b
            L18:
                r9 = r7
                goto L86
            L1b:
                return r2
            L1c:
                r4 = -16
                if (r0 >= r4) goto L49
                int r7 = r7 >> 8
                int r7 = ~r7
                byte r7 = (byte) r7
                if (r7 != 0) goto L34
                int r7 = r9 + 1
                r9 = r8[r9]
                if (r7 < r10) goto L31
                int r7 = androidx.datastore.preferences.protobuf.M1.a(r0, r9)
                return r7
            L31:
                r5 = r9
                r9 = r7
                r7 = r5
            L34:
                if (r7 > r3) goto L48
                r4 = -96
                if (r0 != r1) goto L3c
                if (r7 < r4) goto L48
            L3c:
                r1 = -19
                if (r0 != r1) goto L42
                if (r7 >= r4) goto L48
            L42:
                int r7 = r9 + 1
                r9 = r8[r9]
                if (r9 <= r3) goto L18
            L48:
                return r2
            L49:
                int r1 = r7 >> 8
                int r1 = ~r1
                byte r1 = (byte) r1
                if (r1 != 0) goto L5c
                int r7 = r9 + 1
                r1 = r8[r9]
                if (r7 < r10) goto L5a
                int r7 = androidx.datastore.preferences.protobuf.M1.a(r0, r1)
                return r7
            L5a:
                r9 = 0
                goto L62
            L5c:
                int r7 = r7 >> 16
                byte r7 = (byte) r7
                r5 = r9
                r9 = r7
                r7 = r5
            L62:
                if (r9 != 0) goto L72
                int r9 = r7 + 1
                r7 = r8[r7]
                if (r9 < r10) goto L6f
                int r7 = androidx.datastore.preferences.protobuf.M1.b(r0, r1, r7)
                return r7
            L6f:
                r5 = r9
                r9 = r7
                r7 = r5
            L72:
                if (r1 > r3) goto L85
                int r0 = r0 << 28
                int r1 = r1 + 112
                int r0 = r0 + r1
                int r0 = r0 >> 30
                if (r0 != 0) goto L85
                if (r9 > r3) goto L85
                int r9 = r7 + 1
                r7 = r8[r7]
                if (r7 <= r3) goto L86
            L85:
                return r2
            L86:
                int r7 = p(r8, r9, r10)
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.M1.c.l(int, byte[], int, int):int");
        }

        @Override // androidx.datastore.preferences.protobuf.M1.b
        int o(int i7, ByteBuffer byteBuffer, int i8, int i9) {
            return n(i7, byteBuffer, i8, i9);
        }
    }

    static class d extends IllegalArgumentException {
        d(int i7, int i8) {
            super("Unpaired surrogate at index " + i7 + " of " + i8);
        }
    }

    static final class e extends b {
        e() {
        }

        static boolean p() {
            return L1.S() && L1.T();
        }

        /* JADX WARN: Code restructure failed: missing block: B:22:0x0039, code lost:
        
            return -1;
         */
        /* JADX WARN: Code restructure failed: missing block: B:39:0x0064, code lost:
        
            return -1;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        private static int q(long r10, int r12) {
            /*
                int r0 = s(r10, r12)
                long r1 = (long) r0
                long r10 = r10 + r1
                int r12 = r12 - r0
            L7:
                r0 = 0
                r1 = 0
            L9:
                r2 = 1
                if (r12 <= 0) goto L1a
                long r4 = r10 + r2
                byte r1 = androidx.datastore.preferences.protobuf.L1.y(r10)
                if (r1 < 0) goto L19
                int r12 = r12 + (-1)
                r10 = r4
                goto L9
            L19:
                r10 = r4
            L1a:
                if (r12 != 0) goto L1d
                return r0
            L1d:
                int r0 = r12 + (-1)
                r4 = -32
                r5 = -1
                r6 = -65
                if (r1 >= r4) goto L3a
                if (r0 != 0) goto L29
                return r1
            L29:
                int r12 = r12 + (-2)
                r0 = -62
                if (r1 < r0) goto L39
                long r2 = r2 + r10
                byte r10 = androidx.datastore.preferences.protobuf.L1.y(r10)
                if (r10 <= r6) goto L37
                goto L39
            L37:
                r10 = r2
                goto L7
            L39:
                return r5
            L3a:
                r7 = -16
                r8 = 2
                if (r1 >= r7) goto L65
                r7 = 2
                if (r0 >= r7) goto L48
                int r10 = u(r10, r1, r0)
                return r10
            L48:
                int r12 = r12 + (-3)
                long r2 = r2 + r10
                byte r0 = androidx.datastore.preferences.protobuf.L1.y(r10)
                if (r0 > r6) goto L64
                r7 = -96
                if (r1 != r4) goto L57
                if (r0 < r7) goto L64
            L57:
                r4 = -19
                if (r1 != r4) goto L5d
                if (r0 >= r7) goto L64
            L5d:
                long r10 = r10 + r8
                byte r0 = androidx.datastore.preferences.protobuf.L1.y(r2)
                if (r0 <= r6) goto L7
            L64:
                return r5
            L65:
                r4 = 3
                if (r0 >= r4) goto L6d
                int r10 = u(r10, r1, r0)
                return r10
            L6d:
                int r12 = r12 + (-4)
                long r2 = r2 + r10
                byte r0 = androidx.datastore.preferences.protobuf.L1.y(r10)
                if (r0 > r6) goto L8f
                int r1 = r1 << 28
                int r0 = r0 + 112
                int r1 = r1 + r0
                int r0 = r1 >> 30
                if (r0 != 0) goto L8f
                long r8 = r8 + r10
                byte r0 = androidx.datastore.preferences.protobuf.L1.y(r2)
                if (r0 > r6) goto L8f
                r0 = 3
                long r10 = r10 + r0
                byte r0 = androidx.datastore.preferences.protobuf.L1.y(r8)
                if (r0 <= r6) goto L7
            L8f:
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.M1.e.q(long, int):int");
        }

        /* JADX WARN: Code restructure failed: missing block: B:22:0x0039, code lost:
        
            return -1;
         */
        /* JADX WARN: Code restructure failed: missing block: B:39:0x0064, code lost:
        
            return -1;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        private static int r(byte[] r10, long r11, int r13) {
            /*
                int r0 = t(r10, r11, r13)
                int r13 = r13 - r0
                long r0 = (long) r0
                long r11 = r11 + r0
            L7:
                r0 = 0
                r1 = 0
            L9:
                r2 = 1
                if (r13 <= 0) goto L1a
                long r4 = r11 + r2
                byte r1 = androidx.datastore.preferences.protobuf.L1.A(r10, r11)
                if (r1 < 0) goto L19
                int r13 = r13 + (-1)
                r11 = r4
                goto L9
            L19:
                r11 = r4
            L1a:
                if (r13 != 0) goto L1d
                return r0
            L1d:
                int r0 = r13 + (-1)
                r4 = -32
                r5 = -1
                r6 = -65
                if (r1 >= r4) goto L3a
                if (r0 != 0) goto L29
                return r1
            L29:
                int r13 = r13 + (-2)
                r0 = -62
                if (r1 < r0) goto L39
                long r2 = r2 + r11
                byte r11 = androidx.datastore.preferences.protobuf.L1.A(r10, r11)
                if (r11 <= r6) goto L37
                goto L39
            L37:
                r11 = r2
                goto L7
            L39:
                return r5
            L3a:
                r7 = -16
                r8 = 2
                if (r1 >= r7) goto L65
                r7 = 2
                if (r0 >= r7) goto L48
                int r10 = v(r10, r1, r11, r0)
                return r10
            L48:
                int r13 = r13 + (-3)
                long r2 = r2 + r11
                byte r0 = androidx.datastore.preferences.protobuf.L1.A(r10, r11)
                if (r0 > r6) goto L64
                r7 = -96
                if (r1 != r4) goto L57
                if (r0 < r7) goto L64
            L57:
                r4 = -19
                if (r1 != r4) goto L5d
                if (r0 >= r7) goto L64
            L5d:
                long r11 = r11 + r8
                byte r0 = androidx.datastore.preferences.protobuf.L1.A(r10, r2)
                if (r0 <= r6) goto L7
            L64:
                return r5
            L65:
                r4 = 3
                if (r0 >= r4) goto L6d
                int r10 = v(r10, r1, r11, r0)
                return r10
            L6d:
                int r13 = r13 + (-4)
                long r2 = r2 + r11
                byte r0 = androidx.datastore.preferences.protobuf.L1.A(r10, r11)
                if (r0 > r6) goto L8f
                int r1 = r1 << 28
                int r0 = r0 + 112
                int r1 = r1 + r0
                int r0 = r1 >> 30
                if (r0 != 0) goto L8f
                long r8 = r8 + r11
                byte r0 = androidx.datastore.preferences.protobuf.L1.A(r10, r2)
                if (r0 > r6) goto L8f
                r0 = 3
                long r11 = r11 + r0
                byte r0 = androidx.datastore.preferences.protobuf.L1.A(r10, r8)
                if (r0 <= r6) goto L7
            L8f:
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.M1.e.r(byte[], long, int):int");
        }

        private static int s(long j7, int i7) {
            if (i7 < 16) {
                return 0;
            }
            int i8 = 8 - (((int) j7) & 7);
            int i9 = i8;
            while (i9 > 0) {
                long j8 = 1 + j7;
                if (L1.y(j7) < 0) {
                    return i8 - i9;
                }
                i9--;
                j7 = j8;
            }
            int i10 = i7 - i8;
            while (i10 >= 8 && (L1.K(j7) & M1.f20574b) == 0) {
                j7 += 8;
                i10 -= 8;
            }
            return i7 - i10;
        }

        private static int t(byte[] bArr, long j7, int i7) {
            int i8 = 0;
            if (i7 < 16) {
                return 0;
            }
            while (i8 < i7) {
                long j8 = 1 + j7;
                if (L1.A(bArr, j7) < 0) {
                    return i8;
                }
                i8++;
                j7 = j8;
            }
            return i7;
        }

        private static int u(long j7, int i7, int i8) {
            if (i8 == 0) {
                return M1.n(i7);
            }
            if (i8 == 1) {
                return M1.o(i7, L1.y(j7));
            }
            if (i8 == 2) {
                return M1.p(i7, L1.y(j7), L1.y(j7 + 1));
            }
            throw new AssertionError();
        }

        private static int v(byte[] bArr, int i7, long j7, int i8) {
            if (i8 == 0) {
                return M1.n(i7);
            }
            if (i8 == 1) {
                return M1.o(i7, L1.A(bArr, j7));
            }
            if (i8 == 2) {
                return M1.p(i7, L1.A(bArr, j7), L1.A(bArr, j7 + 1));
            }
            throw new AssertionError();
        }

        @Override // androidx.datastore.preferences.protobuf.M1.b
        String b(byte[] bArr, int i7, int i8) throws InvalidProtocolBufferException {
            if ((i7 | i8 | ((bArr.length - i7) - i8)) < 0) {
                throw new ArrayIndexOutOfBoundsException(String.format("buffer length=%d, index=%d, size=%d", Integer.valueOf(bArr.length), Integer.valueOf(i7), Integer.valueOf(i8)));
            }
            int i9 = i7 + i8;
            char[] cArr = new char[i8];
            int i10 = 0;
            while (i7 < i9) {
                byte bA = L1.A(bArr, i7);
                if (!a.n(bA)) {
                    break;
                }
                i7++;
                a.i(bA, cArr, i10);
                i10++;
            }
            int i11 = i10;
            while (i7 < i9) {
                int i12 = i7 + 1;
                byte bA2 = L1.A(bArr, i7);
                if (a.n(bA2)) {
                    int i13 = i11 + 1;
                    a.i(bA2, cArr, i11);
                    while (i12 < i9) {
                        byte bA3 = L1.A(bArr, i12);
                        if (!a.n(bA3)) {
                            break;
                        }
                        i12++;
                        a.i(bA3, cArr, i13);
                        i13++;
                    }
                    i11 = i13;
                    i7 = i12;
                } else if (a.p(bA2)) {
                    if (i12 >= i9) {
                        throw InvalidProtocolBufferException.d();
                    }
                    i7 += 2;
                    a.k(bA2, L1.A(bArr, i12), cArr, i11);
                    i11++;
                } else if (a.o(bA2)) {
                    if (i12 >= i9 - 1) {
                        throw InvalidProtocolBufferException.d();
                    }
                    int i14 = i7 + 2;
                    i7 += 3;
                    a.j(bA2, L1.A(bArr, i12), L1.A(bArr, i14), cArr, i11);
                    i11++;
                } else {
                    if (i12 >= i9 - 2) {
                        throw InvalidProtocolBufferException.d();
                    }
                    byte bA4 = L1.A(bArr, i12);
                    int i15 = i7 + 3;
                    byte bA5 = L1.A(bArr, i7 + 2);
                    i7 += 4;
                    a.h(bA2, bA4, bA5, L1.A(bArr, i15), cArr, i11);
                    i11 += 2;
                }
            }
            return new String(cArr, 0, i11);
        }

        @Override // androidx.datastore.preferences.protobuf.M1.b
        String d(ByteBuffer byteBuffer, int i7, int i8) throws InvalidProtocolBufferException {
            if ((i7 | i8 | ((byteBuffer.limit() - i7) - i8)) < 0) {
                throw new ArrayIndexOutOfBoundsException(String.format("buffer limit=%d, index=%d, limit=%d", Integer.valueOf(byteBuffer.limit()), Integer.valueOf(i7), Integer.valueOf(i8)));
            }
            long jI = L1.i(byteBuffer) + ((long) i7);
            long j7 = ((long) i8) + jI;
            char[] cArr = new char[i8];
            int i9 = 0;
            while (jI < j7) {
                byte bY = L1.y(jI);
                if (!a.n(bY)) {
                    break;
                }
                jI++;
                a.i(bY, cArr, i9);
                i9++;
            }
            while (jI < j7) {
                long j8 = jI + 1;
                byte bY2 = L1.y(jI);
                if (a.n(bY2)) {
                    int i10 = i9 + 1;
                    a.i(bY2, cArr, i9);
                    while (j8 < j7) {
                        byte bY3 = L1.y(j8);
                        if (!a.n(bY3)) {
                            break;
                        }
                        j8++;
                        a.i(bY3, cArr, i10);
                        i10++;
                    }
                    i9 = i10;
                    jI = j8;
                } else if (a.p(bY2)) {
                    if (j8 >= j7) {
                        throw InvalidProtocolBufferException.d();
                    }
                    jI += 2;
                    a.k(bY2, L1.y(j8), cArr, i9);
                    i9++;
                } else if (a.o(bY2)) {
                    if (j8 >= j7 - 1) {
                        throw InvalidProtocolBufferException.d();
                    }
                    long j9 = 2 + jI;
                    jI += 3;
                    a.j(bY2, L1.y(j8), L1.y(j9), cArr, i9);
                    i9++;
                } else {
                    if (j8 >= j7 - 2) {
                        throw InvalidProtocolBufferException.d();
                    }
                    byte bY4 = L1.y(j8);
                    long j10 = jI + 3;
                    byte bY5 = L1.y(2 + jI);
                    jI += 4;
                    a.h(bY2, bY4, bY5, L1.y(j10), cArr, i9);
                    i9 += 2;
                }
            }
            return new String(cArr, 0, i9);
        }

        @Override // androidx.datastore.preferences.protobuf.M1.b
        int e(CharSequence charSequence, byte[] bArr, int i7, int i8) {
            long j7;
            String str;
            String str2;
            int i9;
            long j8;
            long j9;
            char cCharAt;
            long j10 = i7;
            long j11 = ((long) i8) + j10;
            int length = charSequence.length();
            String str3 = " at index ";
            String str4 = "Failed writing ";
            if (length > i8 || bArr.length - i8 < i7) {
                throw new ArrayIndexOutOfBoundsException("Failed writing " + charSequence.charAt(length - 1) + " at index " + (i7 + i8));
            }
            int i10 = 0;
            while (true) {
                j7 = 1;
                if (i10 >= length || (cCharAt = charSequence.charAt(i10)) >= 128) {
                    break;
                }
                L1.d0(bArr, j10, (byte) cCharAt);
                i10++;
                j10 = 1 + j10;
            }
            if (i10 == length) {
                return (int) j10;
            }
            while (i10 < length) {
                char cCharAt2 = charSequence.charAt(i10);
                if (cCharAt2 >= 128 || j10 >= j11) {
                    if (cCharAt2 >= 2048 || j10 > j11 - 2) {
                        str = str3;
                        str2 = str4;
                        if ((cCharAt2 >= 55296 && 57343 >= cCharAt2) || j10 > j11 - 3) {
                            if (j10 > j11 - 4) {
                                if (55296 <= cCharAt2 && cCharAt2 <= 57343 && ((i9 = i10 + 1) == length || !Character.isSurrogatePair(cCharAt2, charSequence.charAt(i9)))) {
                                    throw new d(i10, length);
                                }
                                throw new ArrayIndexOutOfBoundsException(str2 + cCharAt2 + str + j10);
                            }
                            int i11 = i10 + 1;
                            if (i11 != length) {
                                char cCharAt3 = charSequence.charAt(i11);
                                if (Character.isSurrogatePair(cCharAt2, cCharAt3)) {
                                    int codePoint = Character.toCodePoint(cCharAt2, cCharAt3);
                                    j8 = 1;
                                    L1.d0(bArr, j10, (byte) ((codePoint >>> 18) | 240));
                                    j9 = j11;
                                    L1.d0(bArr, j10 + 1, (byte) (((codePoint >>> 12) & 63) | 128));
                                    long j12 = j10 + 3;
                                    L1.d0(bArr, j10 + 2, (byte) (((codePoint >>> 6) & 63) | 128));
                                    j10 += 4;
                                    L1.d0(bArr, j12, (byte) ((codePoint & 63) | 128));
                                    i10 = i11;
                                } else {
                                    i10 = i11;
                                }
                            }
                            throw new d(i10 - 1, length);
                        }
                        L1.d0(bArr, j10, (byte) ((cCharAt2 >>> '\f') | 480));
                        long j13 = j10 + 2;
                        L1.d0(bArr, j10 + 1, (byte) (((cCharAt2 >>> 6) & 63) | 128));
                        j10 += 3;
                        L1.d0(bArr, j13, (byte) ((cCharAt2 & '?') | 128));
                    } else {
                        str = str3;
                        str2 = str4;
                        long j14 = j10 + j7;
                        L1.d0(bArr, j10, (byte) ((cCharAt2 >>> 6) | 960));
                        j10 += 2;
                        L1.d0(bArr, j14, (byte) ((cCharAt2 & '?') | 128));
                    }
                    j9 = j11;
                    j8 = 1;
                } else {
                    L1.d0(bArr, j10, (byte) cCharAt2);
                    j9 = j11;
                    str2 = str4;
                    j8 = j7;
                    j10 += j7;
                    str = str3;
                }
                i10++;
                str3 = str;
                str4 = str2;
                j7 = j8;
                j11 = j9;
            }
            return (int) j10;
        }

        @Override // androidx.datastore.preferences.protobuf.M1.b
        void h(CharSequence charSequence, ByteBuffer byteBuffer) {
            long j7;
            char c7;
            long j8;
            long j9;
            int i7;
            long j10;
            int i8;
            char cCharAt;
            long jI = L1.i(byteBuffer);
            long jPosition = ((long) byteBuffer.position()) + jI;
            long jLimit = ((long) byteBuffer.limit()) + jI;
            int length = charSequence.length();
            if (length > jLimit - jPosition) {
                throw new ArrayIndexOutOfBoundsException("Failed writing " + charSequence.charAt(length - 1) + " at index " + byteBuffer.limit());
            }
            int i9 = 0;
            while (true) {
                j7 = 1;
                c7 = 128;
                if (i9 >= length || (cCharAt = charSequence.charAt(i9)) >= 128) {
                    break;
                }
                L1.b0(jPosition, (byte) cCharAt);
                i9++;
                jPosition = 1 + jPosition;
            }
            if (i9 == length) {
                byteBuffer.position((int) (jPosition - jI));
                return;
            }
            while (i9 < length) {
                char cCharAt2 = charSequence.charAt(i9);
                if (cCharAt2 < c7 && jPosition < jLimit) {
                    L1.b0(jPosition, (byte) cCharAt2);
                    j8 = jI;
                    j9 = jLimit;
                    i7 = i9;
                    j10 = j7;
                    jPosition += j7;
                } else if (cCharAt2 >= 2048 || jPosition > jLimit - 2) {
                    j8 = jI;
                    if ((cCharAt2 >= 55296 && 57343 >= cCharAt2) || jPosition > jLimit - 3) {
                        if (jPosition > jLimit - 4) {
                            if (55296 <= cCharAt2 && cCharAt2 <= 57343 && ((i8 = i9 + 1) == length || !Character.isSurrogatePair(cCharAt2, charSequence.charAt(i8)))) {
                                throw new d(i9, length);
                            }
                            throw new ArrayIndexOutOfBoundsException("Failed writing " + cCharAt2 + " at index " + jPosition);
                        }
                        i7 = i9 + 1;
                        if (i7 != length) {
                            char cCharAt3 = charSequence.charAt(i7);
                            if (Character.isSurrogatePair(cCharAt2, cCharAt3)) {
                                int codePoint = Character.toCodePoint(cCharAt2, cCharAt3);
                                j10 = 1;
                                L1.b0(jPosition, (byte) ((codePoint >>> 18) | 240));
                                j9 = jLimit;
                                L1.b0(jPosition + 1, (byte) (((codePoint >>> 12) & 63) | 128));
                                long j11 = jPosition + 3;
                                L1.b0(jPosition + 2, (byte) (((codePoint >>> 6) & 63) | 128));
                                jPosition += 4;
                                L1.b0(j11, (byte) ((codePoint & 63) | 128));
                            } else {
                                i9 = i7;
                            }
                        }
                        throw new d(i9 - 1, length);
                    }
                    long j12 = jPosition + j7;
                    L1.b0(jPosition, (byte) ((cCharAt2 >>> '\f') | 480));
                    long j13 = jPosition + 2;
                    L1.b0(j12, (byte) (((cCharAt2 >>> 6) & 63) | 128));
                    jPosition += 3;
                    L1.b0(j13, (byte) ((cCharAt2 & '?') | 128));
                    j9 = jLimit;
                    i7 = i9;
                    j10 = 1;
                    i9 = i7 + 1;
                    jI = j8;
                    j7 = j10;
                    jLimit = j9;
                    c7 = 128;
                } else {
                    j8 = jI;
                    long j14 = jPosition + j7;
                    L1.b0(jPosition, (byte) ((cCharAt2 >>> 6) | 960));
                    jPosition += 2;
                    L1.b0(j14, (byte) ((cCharAt2 & '?') | 128));
                    j9 = jLimit;
                    i7 = i9;
                    j10 = j7;
                }
                i9 = i7 + 1;
                jI = j8;
                j7 = j10;
                jLimit = j9;
                c7 = 128;
            }
            byteBuffer.position((int) (jPosition - jI));
        }

        /* JADX WARN: Code restructure failed: missing block: B:35:0x0059, code lost:
        
            if (androidx.datastore.preferences.protobuf.L1.A(r13, r1) > (-65)) goto L38;
         */
        /* JADX WARN: Code restructure failed: missing block: B:58:0x009e, code lost:
        
            if (androidx.datastore.preferences.protobuf.L1.A(r13, r1) > (-65)) goto L59;
         */
        @Override // androidx.datastore.preferences.protobuf.M1.b
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        int l(int r12, byte[] r13, int r14, int r15) {
            /*
                Method dump skipped, instruction units count: 204
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.M1.e.l(int, byte[], int, int):int");
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x002e, code lost:
        
            if (androidx.datastore.preferences.protobuf.L1.y(r1) > (-65)) goto L17;
         */
        /* JADX WARN: Code restructure failed: missing block: B:35:0x0062, code lost:
        
            if (androidx.datastore.preferences.protobuf.L1.y(r1) > (-65)) goto L36;
         */
        /* JADX WARN: Code restructure failed: missing block: B:56:0x00a3, code lost:
        
            if (androidx.datastore.preferences.protobuf.L1.y(r1) > (-65)) goto L57;
         */
        @Override // androidx.datastore.preferences.protobuf.M1.b
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        int o(int r11, java.nio.ByteBuffer r12, int r13, int r14) {
            /*
                Method dump skipped, instruction units count: 212
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.M1.e.o(int, java.nio.ByteBuffer, int, int):int");
        }
    }

    static {
        f20573a = (!e.p() || C1891e.c()) ? new c() : new e();
    }

    private M1() {
    }

    static String g(ByteBuffer byteBuffer, int i7, int i8) throws InvalidProtocolBufferException {
        return f20573a.a(byteBuffer, i7, i8);
    }

    static String h(byte[] bArr, int i7, int i8) throws InvalidProtocolBufferException {
        return f20573a.b(bArr, i7, i8);
    }

    static int i(CharSequence charSequence, byte[] bArr, int i7, int i8) {
        return f20573a.e(charSequence, bArr, i7, i8);
    }

    static void j(CharSequence charSequence, ByteBuffer byteBuffer) {
        f20573a.f(charSequence, byteBuffer);
    }

    static int k(CharSequence charSequence) {
        int length = charSequence.length();
        int i7 = 0;
        while (i7 < length && charSequence.charAt(i7) < 128) {
            i7++;
        }
        int iL = length;
        while (true) {
            if (i7 < length) {
                char cCharAt = charSequence.charAt(i7);
                if (cCharAt >= 2048) {
                    iL += l(charSequence, i7);
                    break;
                }
                iL += (127 - cCharAt) >>> 31;
                i7++;
            } else {
                break;
            }
        }
        if (iL >= length) {
            return iL;
        }
        throw new IllegalArgumentException("UTF-8 length does not fit in int: " + (((long) iL) + 4294967296L));
    }

    private static int l(CharSequence charSequence, int i7) {
        int length = charSequence.length();
        int i8 = 0;
        while (i7 < length) {
            char cCharAt = charSequence.charAt(i7);
            if (cCharAt < 2048) {
                i8 += (127 - cCharAt) >>> 31;
            } else {
                i8 += 2;
                if (55296 <= cCharAt && cCharAt <= 57343) {
                    if (Character.codePointAt(charSequence, i7) < 65536) {
                        throw new d(i7, length);
                    }
                    i7++;
                }
            }
            i7++;
        }
        return i8;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int m(ByteBuffer byteBuffer, int i7, int i8) {
        int i9 = i8 - 7;
        int i10 = i7;
        while (i10 < i9 && (byteBuffer.getLong(i10) & f20574b) == 0) {
            i10 += 8;
        }
        return i10 - i7;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int n(int i7) {
        if (i7 > -12) {
            return -1;
        }
        return i7;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int o(int i7, int i8) {
        if (i7 > -12 || i8 > -65) {
            return -1;
        }
        return i7 ^ (i8 << 8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int p(int i7, int i8, int i9) {
        if (i7 > -12 || i8 > -65 || i9 > -65) {
            return -1;
        }
        return (i7 ^ (i8 << 8)) ^ (i9 << 16);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int q(ByteBuffer byteBuffer, int i7, int i8, int i9) {
        if (i9 == 0) {
            return n(i7);
        }
        if (i9 == 1) {
            return o(i7, byteBuffer.get(i8));
        }
        if (i9 == 2) {
            return p(i7, byteBuffer.get(i8), byteBuffer.get(i8 + 1));
        }
        throw new AssertionError();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int r(byte[] bArr, int i7, int i8) {
        byte b7 = bArr[i7 - 1];
        int i9 = i8 - i7;
        if (i9 == 0) {
            return n(b7);
        }
        if (i9 == 1) {
            return o(b7, bArr[i7]);
        }
        if (i9 == 2) {
            return p(b7, bArr[i7], bArr[i7 + 1]);
        }
        throw new AssertionError();
    }

    static boolean s(ByteBuffer byteBuffer) {
        return f20573a.i(byteBuffer, byteBuffer.position(), byteBuffer.remaining());
    }

    public static boolean t(byte[] bArr) {
        return f20573a.j(bArr, 0, bArr.length);
    }

    public static boolean u(byte[] bArr, int i7, int i8) {
        return f20573a.j(bArr, i7, i8);
    }

    static int v(int i7, ByteBuffer byteBuffer, int i8, int i9) {
        return f20573a.k(i7, byteBuffer, i8, i9);
    }

    public static int w(int i7, byte[] bArr, int i8, int i9) {
        return f20573a.l(i7, bArr, i8, i9);
    }
}
