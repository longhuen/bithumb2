package org.apache.commons.lang3;

/* JADX INFO: loaded from: classes6.dex */
public enum m {
    JAVA_0_9(1.5f, "0.9"),
    JAVA_1_1(1.1f, "1.1"),
    JAVA_1_2(1.2f, "1.2"),
    JAVA_1_3(1.3f, "1.3"),
    JAVA_1_4(1.4f, "1.4"),
    JAVA_1_5(1.5f, "1.5"),
    JAVA_1_6(1.6f, "1.6"),
    JAVA_1_7(1.7f, "1.7"),
    JAVA_1_8(1.8f, "1.8");


    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private float f151075a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f151076b;

    m(float f7, String str) {
        this.f151075a = f7;
        this.f151076b = str;
    }

    static m b(String str) {
        if ("0.9".equals(str)) {
            return JAVA_0_9;
        }
        if ("1.1".equals(str)) {
            return JAVA_1_1;
        }
        if ("1.2".equals(str)) {
            return JAVA_1_2;
        }
        if ("1.3".equals(str)) {
            return JAVA_1_3;
        }
        if ("1.4".equals(str)) {
            return JAVA_1_4;
        }
        if ("1.5".equals(str)) {
            return JAVA_1_5;
        }
        if ("1.6".equals(str)) {
            return JAVA_1_6;
        }
        if ("1.7".equals(str)) {
            return JAVA_1_7;
        }
        if ("1.8".equals(str)) {
            return JAVA_1_8;
        }
        return null;
    }

    static m c(String str) {
        return b(str);
    }

    public boolean a(m mVar) {
        return this.f151075a >= mVar.f151075a;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.f151076b;
    }
}
