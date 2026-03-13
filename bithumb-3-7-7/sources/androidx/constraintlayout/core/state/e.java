package androidx.constraintlayout.core.state;

import java.util.HashMap;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final e f13026b = new e();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private HashMap<String, f> f13027a = new HashMap<>();

    public static e c() {
        return f13026b;
    }

    public String a(String str) {
        f fVar = this.f13027a.get(str);
        if (fVar != null) {
            return fVar.g();
        }
        return null;
    }

    public String b(String str) {
        f fVar = this.f13027a.get(str);
        if (fVar != null) {
            return fVar.h();
        }
        return null;
    }

    public long d(String str) {
        f fVar = this.f13027a.get(str);
        if (fVar != null) {
            return fVar.e();
        }
        return Long.MAX_VALUE;
    }

    public Set<String> e() {
        return this.f13027a.keySet();
    }

    public void f(String str, f fVar) {
        this.f13027a.put(str, fVar);
    }

    public void g(String str, int i7) {
        f fVar = this.f13027a.get(str);
        if (fVar != null) {
            fVar.a(i7);
        }
    }

    public void h(String str, int i7) {
        f fVar = this.f13027a.get(str);
        if (fVar != null) {
            fVar.b(i7);
        }
    }

    public void i(String str, f fVar) {
        this.f13027a.remove(str);
    }

    public void j(String str, String str2) {
        f fVar = this.f13027a.get(str);
        if (fVar != null) {
            fVar.f(str2);
        }
    }

    public void k(String str, int i7, int i8) {
        f fVar = this.f13027a.get(str);
        if (fVar != null) {
            fVar.d(i7, i8);
        }
    }

    public void l(String str, float f7) {
        f fVar = this.f13027a.get(str);
        if (fVar != null) {
            fVar.c(f7);
        }
    }
}
