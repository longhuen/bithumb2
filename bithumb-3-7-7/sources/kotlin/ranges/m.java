package kotlin.ranges;

import java.util.NoSuchElementException;
import kotlin.collections.AbstractC7294e0;

/* JADX INFO: loaded from: classes5.dex */
public final class m extends AbstractC7294e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f140599a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f140600b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f140601c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f140602d;

    public m(long j7, long j8, long j9) {
        this.f140599a = j9;
        this.f140600b = j8;
        boolean z7 = false;
        if (j9 <= 0 ? j7 >= j8 : j7 <= j8) {
            z7 = true;
        }
        this.f140601c = z7;
        this.f140602d = z7 ? j7 : j8;
    }

    @Override // kotlin.collections.AbstractC7294e0
    public long b() {
        long j7 = this.f140602d;
        if (j7 != this.f140600b) {
            this.f140602d = this.f140599a + j7;
        } else {
            if (!this.f140601c) {
                throw new NoSuchElementException();
            }
            this.f140601c = false;
        }
        return j7;
    }

    public final long d() {
        return this.f140599a;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f140601c;
    }
}
