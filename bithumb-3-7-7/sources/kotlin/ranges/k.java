package kotlin.ranges;

import java.util.NoSuchElementException;
import kotlin.collections.AbstractC7292d0;

/* JADX INFO: loaded from: classes5.dex */
public final class k extends AbstractC7292d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f140591a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f140592b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f140593c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f140594d;

    public k(int i7, int i8, int i9) {
        this.f140591a = i9;
        this.f140592b = i8;
        boolean z7 = false;
        if (i9 <= 0 ? i7 >= i8 : i7 <= i8) {
            z7 = true;
        }
        this.f140593c = z7;
        this.f140594d = z7 ? i7 : i8;
    }

    @Override // kotlin.collections.AbstractC7292d0
    public int b() {
        int i7 = this.f140594d;
        if (i7 != this.f140592b) {
            this.f140594d = this.f140591a + i7;
        } else {
            if (!this.f140593c) {
                throw new NoSuchElementException();
            }
            this.f140593c = false;
        }
        return i7;
    }

    public final int d() {
        return this.f140591a;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f140593c;
    }
}
