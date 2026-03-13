package androidx.work.impl.constraints;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f30768a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f30769b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f30770c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f30771d;

    public b(boolean isConnected, boolean isValidated, boolean isMetered, boolean isNotRoaming) {
        this.f30768a = isConnected;
        this.f30769b = isValidated;
        this.f30770c = isMetered;
        this.f30771d = isNotRoaming;
    }

    public boolean a() {
        return this.f30768a;
    }

    public boolean b() {
        return this.f30770c;
    }

    public boolean c() {
        return this.f30771d;
    }

    public boolean d() {
        return this.f30769b;
    }

    public boolean equals(Object o7) {
        if (this == o7) {
            return true;
        }
        if (!(o7 instanceof b)) {
            return false;
        }
        b bVar = (b) o7;
        return this.f30768a == bVar.f30768a && this.f30769b == bVar.f30769b && this.f30770c == bVar.f30770c && this.f30771d == bVar.f30771d;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [boolean, int] */
    public int hashCode() {
        ?? r02 = this.f30768a;
        int i7 = r02;
        if (this.f30769b) {
            i7 = r02 + 16;
        }
        int i8 = i7;
        if (this.f30770c) {
            i8 = i7 + 256;
        }
        return this.f30771d ? i8 + 4096 : i8;
    }

    @NonNull
    public String toString() {
        return String.format("[ Connected=%b Validated=%b Metered=%b NotRoaming=%b ]", Boolean.valueOf(this.f30768a), Boolean.valueOf(this.f30769b), Boolean.valueOf(this.f30770c), Boolean.valueOf(this.f30771d));
    }
}
