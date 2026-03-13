package io.reactivex.exceptions;

import com.xshield.dc;
import java.io.PrintStream;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import u5.f;

/* JADX INFO: loaded from: classes5.dex */
public final class CompositeException extends RuntimeException {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final long f132689d = 3026362227162912146L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<Throwable> f132690a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f132691b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Throwable f132692c;

    static final class a extends RuntimeException {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final long f132693a = 3875212506787802066L;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final String f132694b = "Chain of Causes for CompositeException In Order Received =>";

        a() {
        }

        @Override // java.lang.Throwable
        public String getMessage() {
            return f132694b;
        }
    }

    static abstract class b {
        b() {
        }

        abstract void a(Object obj);
    }

    static final class c extends b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final PrintStream f132695a;

        c(PrintStream printStream) {
            this.f132695a = printStream;
        }

        @Override // io.reactivex.exceptions.CompositeException.b
        void a(Object obj) {
            this.f132695a.println(obj);
        }
    }

    static final class d extends b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final PrintWriter f132696a;

        d(PrintWriter printWriter) {
            this.f132696a = printWriter;
        }

        @Override // io.reactivex.exceptions.CompositeException.b
        void a(Object obj) {
            this.f132696a.println(obj);
        }
    }

    public CompositeException(@f Throwable... thArr) {
        this(thArr == null ? Collections.singletonList(new NullPointerException(dc.m992(-872421965))) : Arrays.asList(thArr));
    }

    private void a(StringBuilder sb, Throwable th, String str) {
        sb.append(str);
        sb.append(th);
        sb.append('\n');
        for (StackTraceElement stackTraceElement : th.getStackTrace()) {
            sb.append(dc.m985(-86244236));
            sb.append(stackTraceElement);
            sb.append('\n');
        }
        if (th.getCause() != null) {
            sb.append("\tCaused by: ");
            a(sb, th.getCause(), "");
        }
    }

    private List<Throwable> c(Throwable th) {
        ArrayList arrayList = new ArrayList();
        Throwable cause = th.getCause();
        if (cause != null && cause != th) {
            while (true) {
                arrayList.add(cause);
                Throwable cause2 = cause.getCause();
                if (cause2 == null || cause2 == cause) {
                    break;
                }
                cause = cause2;
            }
        }
        return arrayList;
    }

    private void e(b bVar) {
        StringBuilder sb = new StringBuilder(128);
        sb.append(this);
        sb.append('\n');
        for (StackTraceElement stackTraceElement : getStackTrace()) {
            sb.append(dc.m998(2054232903));
            sb.append(stackTraceElement);
            sb.append('\n');
        }
        int i7 = 1;
        for (Throwable th : this.f132690a) {
            sb.append(dc.m991(-624407610));
            sb.append(i7);
            sb.append(dc.m992(-872421517));
            a(sb, th, dc.m992(-872421461));
            i7++;
        }
        bVar.a(sb.toString());
    }

    @f
    public List<Throwable> b() {
        return this.f132690a;
    }

    Throwable d(Throwable th) {
        Throwable cause = th.getCause();
        if (cause == null || th == cause) {
            return th;
        }
        while (true) {
            Throwable cause2 = cause.getCause();
            if (cause2 == null || cause2 == cause) {
                break;
            }
            cause = cause2;
        }
        return cause;
    }

    public int f() {
        return this.f132690a.size();
    }

    @Override // java.lang.Throwable
    @f
    public synchronized Throwable getCause() {
        try {
            if (this.f132692c == null) {
                a aVar = new a();
                HashSet hashSet = new HashSet();
                Iterator<Throwable> it = this.f132690a.iterator();
                Throwable thD = aVar;
                while (it.hasNext()) {
                    Throwable next = it.next();
                    if (!hashSet.contains(next)) {
                        hashSet.add(next);
                        for (Throwable th : c(next)) {
                            if (hashSet.contains(th)) {
                                next = new RuntimeException("Duplicate found in causal chain so cropping to prevent loop ...");
                            } else {
                                hashSet.add(th);
                            }
                        }
                        try {
                            thD.initCause(next);
                        } catch (Throwable unused) {
                        }
                        thD = d(thD);
                    }
                }
                this.f132692c = aVar;
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return this.f132692c;
    }

    @Override // java.lang.Throwable
    @f
    public String getMessage() {
        return this.f132691b;
    }

    @Override // java.lang.Throwable
    public void printStackTrace() {
        printStackTrace(System.err);
    }

    @Override // java.lang.Throwable
    public void printStackTrace(PrintStream printStream) {
        e(new c(printStream));
    }

    @Override // java.lang.Throwable
    public void printStackTrace(PrintWriter printWriter) {
        e(new d(printWriter));
    }

    public CompositeException(@f Iterable<? extends Throwable> iterable) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        ArrayList arrayList = new ArrayList();
        if (iterable != null) {
            for (Throwable th : iterable) {
                if (th instanceof CompositeException) {
                    linkedHashSet.addAll(((CompositeException) th).b());
                } else if (th != null) {
                    linkedHashSet.add(th);
                } else {
                    linkedHashSet.add(new NullPointerException(dc.m997(-719059491)));
                }
            }
        } else {
            linkedHashSet.add(new NullPointerException(dc.m998(2054232439)));
        }
        if (!linkedHashSet.isEmpty()) {
            arrayList.addAll(linkedHashSet);
            List<Throwable> listUnmodifiableList = Collections.unmodifiableList(arrayList);
            this.f132690a = listUnmodifiableList;
            this.f132691b = listUnmodifiableList.size() + " exceptions occurred. ";
            return;
        }
        throw new IllegalArgumentException(dc.m991(-624408514));
    }
}
