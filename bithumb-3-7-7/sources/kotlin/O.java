package kotlin;

/* JADX INFO: loaded from: classes5.dex */
class O extends N {
    @InterfaceC7318e0(version = "1.4")
    @kotlin.internal.f
    private static final int T0(byte b7) {
        return Integer.numberOfLeadingZeros(b7 & w0.f144910d) - 24;
    }

    @InterfaceC7318e0(version = "1.4")
    @kotlin.internal.f
    private static final int U0(short s7) {
        return Integer.numberOfLeadingZeros(s7 & K0.f139875d) - 16;
    }

    @InterfaceC7318e0(version = "1.4")
    @kotlin.internal.f
    private static final int V0(byte b7) {
        return Integer.bitCount(b7 & w0.f144910d);
    }

    @InterfaceC7318e0(version = "1.4")
    @kotlin.internal.f
    private static final int W0(short s7) {
        return Integer.bitCount(s7 & K0.f139875d);
    }

    @InterfaceC7318e0(version = "1.4")
    @kotlin.internal.f
    private static final int X0(byte b7) {
        return Integer.numberOfTrailingZeros(b7 | w0.f144909c);
    }

    @InterfaceC7318e0(version = "1.4")
    @kotlin.internal.f
    private static final int Y0(short s7) {
        return Integer.numberOfTrailingZeros(s7 | 65536);
    }

    @InterfaceC7318e0(version = "1.6")
    @R0(markerClass = {InterfaceC7509s.class})
    public static final byte Z0(byte b7, int i7) {
        int i8 = i7 & 7;
        return (byte) (((b7 & 255) >>> (8 - i8)) | (b7 << i8));
    }

    @InterfaceC7318e0(version = "1.6")
    @R0(markerClass = {InterfaceC7509s.class})
    public static final short a1(short s7, int i7) {
        int i8 = i7 & 15;
        return (short) (((s7 & 65535) >>> (16 - i8)) | (s7 << i8));
    }

    @InterfaceC7318e0(version = "1.6")
    @R0(markerClass = {InterfaceC7509s.class})
    public static final byte b1(byte b7, int i7) {
        int i8 = i7 & 7;
        return (byte) (((b7 & 255) >>> i8) | (b7 << (8 - i8)));
    }

    @InterfaceC7318e0(version = "1.6")
    @R0(markerClass = {InterfaceC7509s.class})
    public static final short c1(short s7, int i7) {
        int i8 = i7 & 15;
        return (short) (((s7 & 65535) >>> i8) | (s7 << (16 - i8)));
    }

    @InterfaceC7318e0(version = "1.4")
    @kotlin.internal.f
    private static final byte d1(byte b7) {
        return (byte) Integer.highestOneBit(b7 & w0.f144910d);
    }

    @InterfaceC7318e0(version = "1.4")
    @kotlin.internal.f
    private static final short e1(short s7) {
        return (short) Integer.highestOneBit(s7 & K0.f139875d);
    }

    @InterfaceC7318e0(version = "1.4")
    @kotlin.internal.f
    private static final byte f1(byte b7) {
        return (byte) Integer.lowestOneBit(b7);
    }

    @InterfaceC7318e0(version = "1.4")
    @kotlin.internal.f
    private static final short g1(short s7) {
        return (short) Integer.lowestOneBit(s7);
    }
}
