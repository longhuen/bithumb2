package com.google.android.gms.common.data;

import androidx.annotation.NonNull;
import com.google.android.gms.common.data.d;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
public final class e implements d, d.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private HashSet<d> f94810a = new HashSet<>();

    @Override // com.google.android.gms.common.data.d
    public void a(int i7, int i8) {
        Iterator<d> it = this.f94810a.iterator();
        while (it.hasNext()) {
            it.next().a(i7, i8);
        }
    }

    @Override // com.google.android.gms.common.data.d
    public void b(int i7, int i8) {
        Iterator<d> it = this.f94810a.iterator();
        while (it.hasNext()) {
            it.next().b(i7, i8);
        }
    }

    @Override // com.google.android.gms.common.data.d.a
    public void c(@NonNull d dVar) {
        this.f94810a.remove(dVar);
    }

    @Override // com.google.android.gms.common.data.d.a
    public void d(@NonNull d dVar) {
        this.f94810a.add(dVar);
    }

    @Override // com.google.android.gms.common.data.d
    public void e(int i7, int i8, int i9) {
        Iterator<d> it = this.f94810a.iterator();
        while (it.hasNext()) {
            it.next().e(i7, i8, i9);
        }
    }

    @Override // com.google.android.gms.common.data.d
    public void f(int i7, int i8) {
        Iterator<d> it = this.f94810a.iterator();
        while (it.hasNext()) {
            it.next().f(i7, i8);
        }
    }

    @Override // com.google.android.gms.common.data.d
    public void g() {
        Iterator<d> it = this.f94810a.iterator();
        while (it.hasNext()) {
            it.next().g();
        }
    }

    public void h() {
        this.f94810a.clear();
    }

    public boolean i() {
        return !this.f94810a.isEmpty();
    }
}
