package kotlin.jvm.internal;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public abstract class b0<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f140409a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f140410b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    private final T[] f140411c;

    public b0(int i7) {
        this.f140409a = i7;
        this.f140411c = (T[]) new Object[i7];
    }

    private static /* synthetic */ void d() {
    }

    public final void a(@NotNull T spreadArgument) {
        Intrinsics.checkNotNullParameter(spreadArgument, "spreadArgument");
        T[] tArr = this.f140411c;
        int i7 = this.f140410b;
        this.f140410b = i7 + 1;
        tArr[i7] = spreadArgument;
    }

    protected final int b() {
        return this.f140410b;
    }

    protected abstract int c(@NotNull T t7);

    protected final void e(int i7) {
        this.f140410b = i7;
    }

    protected final int f() {
        int i7 = this.f140409a - 1;
        int iC = 0;
        if (i7 >= 0) {
            int i8 = 0;
            while (true) {
                T t7 = this.f140411c[i8];
                iC += t7 != null ? c(t7) : 1;
                if (i8 == i7) {
                    break;
                }
                i8++;
            }
        }
        return iC;
    }

    @NotNull
    protected final T g(@NotNull T values, @NotNull T result) {
        int i7;
        Intrinsics.checkNotNullParameter(values, "values");
        Intrinsics.checkNotNullParameter(result, "result");
        int i8 = this.f140409a - 1;
        int i9 = 0;
        if (i8 >= 0) {
            int i10 = 0;
            int i11 = 0;
            i7 = 0;
            while (true) {
                T t7 = this.f140411c[i10];
                if (t7 != null) {
                    if (i11 < i10) {
                        int i12 = i10 - i11;
                        System.arraycopy(values, i11, result, i7, i12);
                        i7 += i12;
                    }
                    int iC = c(t7);
                    System.arraycopy(t7, 0, result, i7, iC);
                    i7 += iC;
                    i11 = i10 + 1;
                }
                if (i10 == i8) {
                    break;
                }
                i10++;
            }
            i9 = i11;
        } else {
            i7 = 0;
        }
        int i13 = this.f140409a;
        if (i9 < i13) {
            System.arraycopy(values, i9, result, i7, i13 - i9);
        }
        return result;
    }
}
