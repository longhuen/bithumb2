package com.bumptech.glide.load.engine;

import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.P;
import com.xshield.dc;
import java.io.IOException;
import java.io.PrintStream;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class GlideException extends Exception {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final long f91727g = 1;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final StackTraceElement[] f91728h = new StackTraceElement[0];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<Throwable> f91729a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private com.bumptech.glide.load.f f91730b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private com.bumptech.glide.load.a f91731c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Class<?> f91732d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f91733e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @P
    private Exception f91734f;

    public GlideException(String str) {
        this(str, (List<Throwable>) Collections.emptyList());
    }

    private void a(Throwable th, List<Throwable> list) {
        if (!(th instanceof GlideException)) {
            list.add(th);
            return;
        }
        Iterator<Throwable> it = ((GlideException) th).e().iterator();
        while (it.hasNext()) {
            a(it.next(), list);
        }
    }

    private static void b(List<Throwable> list, Appendable appendable) {
        try {
            c(list, appendable);
        } catch (IOException e7) {
            throw new RuntimeException(e7);
        }
    }

    private static void c(List<Throwable> list, Appendable appendable) throws IOException {
        int size = list.size();
        int i7 = 0;
        while (i7 < size) {
            int i8 = i7 + 1;
            appendable.append(dc.m996(-61872934)).append(String.valueOf(i8)).append(dc.m996(-61873022)).append(String.valueOf(size)).append(dc.m992(-874707029));
            Throwable th = list.get(i7);
            if (th instanceof GlideException) {
                ((GlideException) th).i(appendable);
            } else {
                d(th, appendable);
            }
            i7 = i8;
        }
    }

    private static void d(Throwable th, Appendable appendable) {
        try {
            appendable.append(th.getClass().toString()).append(": ").append(th.getMessage()).append('\n');
        } catch (IOException unused) {
            throw new RuntimeException(th);
        }
    }

    private void i(Appendable appendable) {
        d(this, appendable);
        b(e(), new a(appendable));
    }

    public List<Throwable> e() {
        return this.f91729a;
    }

    @P
    public Exception f() {
        return this.f91734f;
    }

    @Override // java.lang.Throwable
    public Throwable fillInStackTrace() {
        return this;
    }

    public List<Throwable> g() {
        ArrayList arrayList = new ArrayList();
        a(this, arrayList);
        return arrayList;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        StringBuilder sb = new StringBuilder(71);
        sb.append(this.f91733e);
        Class<?> cls = this.f91732d;
        String strM991 = dc.m991(-622136802);
        sb.append(cls != null ? strM991 + this.f91732d : "");
        sb.append(this.f91731c != null ? strM991 + this.f91731c : "");
        sb.append(this.f91730b != null ? strM991 + this.f91730b : "");
        List<Throwable> listG = g();
        if (listG.isEmpty()) {
            return sb.toString();
        }
        if (listG.size() == 1) {
            sb.append(dc.m991(-622155066));
        } else {
            sb.append(dc.m991(-622156418));
            sb.append(listG.size());
            sb.append(dc.m996(-61871342));
        }
        for (Throwable th : listG) {
            sb.append('\n');
            sb.append(th.getClass().getName());
            sb.append('(');
            sb.append(th.getMessage());
            sb.append(')');
        }
        sb.append(dc.m996(-61871422));
        return sb.toString();
    }

    public void h(String str) {
        List<Throwable> listG = g();
        int size = listG.size();
        int i7 = 0;
        while (i7 < size) {
            StringBuilder sb = new StringBuilder();
            sb.append(dc.m992(-874706157));
            int i8 = i7 + 1;
            sb.append(i8);
            sb.append(dc.m996(-61873022));
            sb.append(size);
            sb.append(dc.m990(1113310649));
            Log.i(str, sb.toString(), listG.get(i7));
            i7 = i8;
        }
    }

    void j(com.bumptech.glide.load.f fVar, com.bumptech.glide.load.a aVar) {
        k(fVar, aVar, null);
    }

    void k(com.bumptech.glide.load.f fVar, com.bumptech.glide.load.a aVar, Class<?> cls) {
        this.f91730b = fVar;
        this.f91731c = aVar;
        this.f91732d = cls;
    }

    public void l(@P Exception exc) {
        this.f91734f = exc;
    }

    @Override // java.lang.Throwable
    public void printStackTrace() {
        printStackTrace(System.err);
    }

    public GlideException(String str, Throwable th) {
        this(str, (List<Throwable>) Collections.singletonList(th));
    }

    @Override // java.lang.Throwable
    public void printStackTrace(PrintStream printStream) {
        i(printStream);
    }

    public GlideException(String str, List<Throwable> list) {
        this.f91733e = str;
        setStackTrace(f91728h);
        this.f91729a = list;
    }

    @Override // java.lang.Throwable
    public void printStackTrace(PrintWriter printWriter) {
        i(printWriter);
    }

    private static final class a implements Appendable {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final String f91735c = "";

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final String f91736d = "  ";

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Appendable f91737a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f91738b = true;

        a(Appendable appendable) {
            this.f91737a = appendable;
        }

        @NonNull
        private CharSequence a(@P CharSequence charSequence) {
            return charSequence == null ? "" : charSequence;
        }

        @Override // java.lang.Appendable
        public Appendable append(char c7) throws IOException {
            if (this.f91738b) {
                this.f91738b = false;
                this.f91737a.append(dc.m986(1246744152));
            }
            this.f91738b = c7 == '\n';
            this.f91737a.append(c7);
            return this;
        }

        @Override // java.lang.Appendable
        public Appendable append(@P CharSequence charSequence) throws IOException {
            CharSequence charSequenceA = a(charSequence);
            return append(charSequenceA, 0, charSequenceA.length());
        }

        @Override // java.lang.Appendable
        public Appendable append(@P CharSequence charSequence, int i7, int i8) throws IOException {
            CharSequence charSequenceA = a(charSequence);
            boolean z7 = false;
            if (this.f91738b) {
                this.f91738b = false;
                this.f91737a.append(f91736d);
            }
            if (charSequenceA.length() > 0 && charSequenceA.charAt(i8 - 1) == '\n') {
                z7 = true;
            }
            this.f91738b = z7;
            this.f91737a.append(charSequenceA, i7, i8);
            return this;
        }
    }
}
