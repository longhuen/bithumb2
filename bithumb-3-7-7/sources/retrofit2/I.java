package retrofit2;

import java.lang.annotation.Annotation;

/* JADX INFO: loaded from: classes6.dex */
final class I implements H {

    /* JADX INFO: renamed from: h3, reason: collision with root package name */
    private static final H f156952h3 = new I();

    I() {
    }

    static Annotation[] a(Annotation[] annotationArr) {
        if (J.l(annotationArr, H.class)) {
            return annotationArr;
        }
        Annotation[] annotationArr2 = new Annotation[annotationArr.length + 1];
        annotationArr2[0] = f156952h3;
        System.arraycopy(annotationArr, 0, annotationArr2, 1, annotationArr.length);
        return annotationArr2;
    }

    @Override // java.lang.annotation.Annotation
    public Class<? extends Annotation> annotationType() {
        return H.class;
    }

    @Override // java.lang.annotation.Annotation
    public boolean equals(Object obj) {
        return obj instanceof H;
    }

    @Override // java.lang.annotation.Annotation
    public int hashCode() {
        return 0;
    }

    @Override // java.lang.annotation.Annotation
    public String toString() {
        return "@" + H.class.getName() + "()";
    }
}
