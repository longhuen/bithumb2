package kotlin;

import java.io.Serializable;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: kotlin.z, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public final class C7559z<T> implements D<T>, Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final T f144917a;

    public C7559z(T t7) {
        this.f144917a = t7;
    }

    @Override // kotlin.D
    public T getValue() {
        return this.f144917a;
    }

    @Override // kotlin.D
    public boolean isInitialized() {
        return true;
    }

    @NotNull
    public String toString() {
        return String.valueOf(getValue());
    }
}
