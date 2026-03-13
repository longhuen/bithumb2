package kotlin.io;

import java.io.BufferedReader;
import java.io.IOException;
import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
final class q implements Sequence<String> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final BufferedReader f140374a;

    public static final class a implements Iterator<String>, K5.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f140375a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f140376b;

        a() {
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public String next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            String str = this.f140375a;
            this.f140375a = null;
            Intrinsics.m(str);
            return str;
        }

        @Override // java.util.Iterator
        public boolean hasNext() throws IOException {
            if (this.f140375a == null && !this.f140376b) {
                String line = q.this.f140374a.readLine();
                this.f140375a = line;
                if (line == null) {
                    this.f140376b = true;
                }
            }
            return this.f140375a != null;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public q(@NotNull BufferedReader reader) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.f140374a = reader;
    }

    @Override // kotlin.sequences.Sequence
    @NotNull
    public Iterator<String> iterator() {
        return new a();
    }
}
