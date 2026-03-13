package androidx.constraintlayout.core.parser;

import androidx.core.os.C1717i;

/* JADX INFO: loaded from: classes.dex */
public class CLParsingException extends Exception {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f12906a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f12907b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f12908c;

    public CLParsingException(String str, c cVar) {
        this.f12906a = str;
        if (cVar != null) {
            this.f12908c = cVar.t();
            this.f12907b = cVar.q();
        } else {
            this.f12908c = C1717i.f18602b;
            this.f12907b = 0;
        }
    }

    public String a() {
        return this.f12906a + " (" + this.f12908c + " at line " + this.f12907b + ")";
    }

    @Override // java.lang.Throwable
    public String toString() {
        return "CLParsingException (" + hashCode() + ") : " + a();
    }
}
