package com.scichart.core.utility;

import com.xshield.dc;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class i {

    class a implements Iterable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f125563a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f125564b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ H4.d f125565c;

        /* JADX INFO: renamed from: com.scichart.core.utility.i$a$a, reason: collision with other inner class name */
        class C0996a implements Iterator {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private int f125566a;

            C0996a() {
                this.f125566a = a.this.f125563a;
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                int i7 = this.f125566a;
                a aVar = a.this;
                return i7 < aVar.f125563a + aVar.f125564b;
            }

            @Override // java.util.Iterator
            public Object next() {
                H4.d dVar = a.this.f125565c;
                int i7 = this.f125566a;
                this.f125566a = i7 + 1;
                return dVar.c(Integer.valueOf(i7));
            }

            @Override // java.util.Iterator
            public void remove() {
                throw new UnsupportedOperationException(dc.m985(-85739556));
            }
        }

        a(int i7, int i8, H4.d dVar) {
            this.f125563a = i7;
            this.f125564b = i8;
            this.f125565c = dVar;
        }

        @Override // java.lang.Iterable
        public Iterator iterator() {
            return new C0996a();
        }
    }

    public static <T> Iterable<T> a(int i7, int i8, H4.d<Integer, T> dVar) {
        return new a(i7, i8, dVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static <T> T[] b(Iterable<T> iterable, Class<T> cls) {
        List listC = iterable instanceof List ? (List) iterable : c(iterable);
        return (T[]) listC.toArray((Object[]) Array.newInstance((Class<?>) cls, listC.size()));
    }

    public static <T> List<T> c(Iterable<T> iterable) {
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        return arrayList;
    }
}
