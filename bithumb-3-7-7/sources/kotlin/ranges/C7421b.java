package kotlin.ranges;

import java.util.NoSuchElementException;
import kotlin.collections.E;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: kotlin.ranges.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public final class C7421b extends E {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f140573a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f140574b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f140575c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f140576d;

    public C7421b(char c7, char c8, int i7) {
        this.f140573a = i7;
        this.f140574b = c8;
        boolean z7 = false;
        if (i7 <= 0 ? Intrinsics.r(c7, c8) >= 0 : Intrinsics.r(c7, c8) <= 0) {
            z7 = true;
        }
        this.f140575c = z7;
        this.f140576d = z7 ? c7 : c8;
    }

    @Override // kotlin.collections.E
    public char b() {
        int i7 = this.f140576d;
        if (i7 != this.f140574b) {
            this.f140576d = this.f140573a + i7;
        } else {
            if (!this.f140575c) {
                throw new NoSuchElementException();
            }
            this.f140575c = false;
        }
        return (char) i7;
    }

    public final int d() {
        return this.f140573a;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f140575c;
    }
}
