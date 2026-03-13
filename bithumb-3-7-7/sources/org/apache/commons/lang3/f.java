package org.apache.commons.lang3;

import java.io.Serializable;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes6.dex */
final class f implements Iterable<Character>, Serializable {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final long f151036e = 8270183163158333422L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final char f151037a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final char f151038b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f151039c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private transient String f151040d;

    private static class b implements Iterator<Character> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private char f151041a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final f f151042b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f151043c;

        private void b() {
            if (!this.f151042b.f151039c) {
                if (this.f151041a < this.f151042b.f151038b) {
                    this.f151041a = (char) (this.f151041a + 1);
                    return;
                } else {
                    this.f151043c = false;
                    return;
                }
            }
            char c7 = this.f151041a;
            if (c7 == 65535) {
                this.f151043c = false;
                return;
            }
            if (c7 + 1 != this.f151042b.f151037a) {
                this.f151041a = (char) (this.f151041a + 1);
            } else if (this.f151042b.f151038b == 65535) {
                this.f151043c = false;
            } else {
                this.f151041a = (char) (this.f151042b.f151038b + 1);
            }
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Character next() {
            if (!this.f151043c) {
                throw new NoSuchElementException();
            }
            char c7 = this.f151041a;
            b();
            return Character.valueOf(c7);
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f151043c;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }

        private b(f fVar) {
            this.f151042b = fVar;
            this.f151043c = true;
            if (!fVar.f151039c) {
                this.f151041a = fVar.f151037a;
                return;
            }
            if (fVar.f151037a != 0) {
                this.f151041a = (char) 0;
            } else if (fVar.f151038b == 65535) {
                this.f151043c = false;
            } else {
                this.f151041a = (char) (fVar.f151038b + 1);
            }
        }
    }

    private f(char c7, char c8, boolean z7) {
        if (c7 > c8) {
            c8 = c7;
            c7 = c8;
        }
        this.f151037a = c7;
        this.f151038b = c8;
        this.f151039c = z7;
    }

    public static f q(char c7) {
        return new f(c7, c7, false);
    }

    public static f r(char c7, char c8) {
        return new f(c7, c8, false);
    }

    public static f v(char c7) {
        return new f(c7, c7, true);
    }

    public static f y(char c7, char c8) {
        return new f(c7, c8, true);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return this.f151037a == fVar.f151037a && this.f151038b == fVar.f151038b && this.f151039c == fVar.f151039c;
    }

    public int hashCode() {
        return this.f151037a + 'S' + (this.f151038b * 7) + (this.f151039c ? 1 : 0);
    }

    @Override // java.lang.Iterable
    public Iterator<Character> iterator() {
        return new b();
    }

    public boolean j(char c7) {
        return (c7 >= this.f151037a && c7 <= this.f151038b) != this.f151039c;
    }

    public boolean l(f fVar) {
        if (fVar != null) {
            return this.f151039c ? fVar.f151039c ? this.f151037a >= fVar.f151037a && this.f151038b <= fVar.f151038b : fVar.f151038b < this.f151037a || fVar.f151037a > this.f151038b : fVar.f151039c ? this.f151037a == 0 && this.f151038b == 65535 : this.f151037a <= fVar.f151037a && this.f151038b >= fVar.f151038b;
        }
        throw new IllegalArgumentException("The Range must not be null");
    }

    public char o() {
        return this.f151038b;
    }

    public char p() {
        return this.f151037a;
    }

    public boolean t() {
        return this.f151039c;
    }

    public String toString() {
        if (this.f151040d == null) {
            StringBuilder sb = new StringBuilder(4);
            if (t()) {
                sb.append('^');
            }
            sb.append(this.f151037a);
            if (this.f151037a != this.f151038b) {
                sb.append('-');
                sb.append(this.f151038b);
            }
            this.f151040d = sb.toString();
        }
        return this.f151040d;
    }
}
