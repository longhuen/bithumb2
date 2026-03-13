package kotlin.text;

import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: kotlin.text.k, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
final class C7543k implements Iterator<String>, K5.a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    private static final a f144816f = new a(null);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Deprecated
    public static final int f144817g = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @Deprecated
    public static final int f144818h = 1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Deprecated
    public static final int f144819i = 2;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final CharSequence f144820a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f144821b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f144822c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f144823d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f144824e;

    /* JADX INFO: renamed from: kotlin.text.k$a */
    private static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public C7543k(@NotNull CharSequence string) {
        Intrinsics.checkNotNullParameter(string, "string");
        this.f144820a = string;
    }

    @Override // java.util.Iterator
    @NotNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public String next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        this.f144821b = 0;
        int i7 = this.f144823d;
        int i8 = this.f144822c;
        this.f144822c = this.f144824e + i7;
        return this.f144820a.subSequence(i8, i7).toString();
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        int i7;
        int i8;
        int i9 = this.f144821b;
        if (i9 != 0) {
            return i9 == 1;
        }
        if (this.f144824e < 0) {
            this.f144821b = 2;
            return false;
        }
        int length = this.f144820a.length();
        int length2 = this.f144820a.length();
        for (int i10 = this.f144822c; i10 < length2; i10++) {
            char cCharAt = this.f144820a.charAt(i10);
            if (cCharAt == '\n' || cCharAt == '\r') {
                i7 = (cCharAt == '\r' && (i8 = i10 + 1) < this.f144820a.length() && this.f144820a.charAt(i8) == '\n') ? 2 : 1;
                length = i10;
                this.f144821b = 1;
                this.f144824e = i7;
                this.f144823d = length;
                return true;
            }
        }
        i7 = -1;
        this.f144821b = 1;
        this.f144824e = i7;
        this.f144823d = length;
        return true;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
