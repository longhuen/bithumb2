package com.scichart.drawing.opengl;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: com.scichart.drawing.opengl.s, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
abstract class EnumC6889s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final EnumC6889s f125963a = new a("OpenGLES20", 0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final /* synthetic */ EnumC6889s[] f125964b = a();

    /* JADX INFO: renamed from: com.scichart.drawing.opengl.s$a */
    enum a extends EnumC6889s {
        a(String str, int i7) {
            super(str, i7, null);
        }

        @Override // com.scichart.drawing.opengl.EnumC6889s
        public int[] b() {
            return new int[]{12440, 2, 12344};
        }
    }

    private EnumC6889s(String str, int i7) {
    }

    private static /* synthetic */ EnumC6889s[] a() {
        return new EnumC6889s[]{f125963a};
    }

    public static EnumC6889s valueOf(String str) {
        return (EnumC6889s) Enum.valueOf(EnumC6889s.class, str);
    }

    public static EnumC6889s[] values() {
        return (EnumC6889s[]) f125964b.clone();
    }

    public abstract int[] b();

    /* synthetic */ EnumC6889s(String str, int i7, a aVar) {
        this(str, i7);
    }
}
