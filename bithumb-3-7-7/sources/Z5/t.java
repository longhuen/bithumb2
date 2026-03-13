package Z5;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public enum t {
    IN("in"),
    OUT("out"),
    INV("");


    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final String f7659a;

    t(String str) {
        this.f7659a = str;
    }

    @Override // java.lang.Enum
    @NotNull
    public String toString() {
        return this.f7659a;
    }
}
