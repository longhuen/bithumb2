package com.airbnb.lottie;

import android.util.Log;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class Y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f33928a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Set<b> f33929b = new androidx.collection.c();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map<String, com.airbnb.lottie.utils.h> f33930c = new HashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Comparator<androidx.core.util.t<String, Float>> f33931d = new a();

    class a implements Comparator<androidx.core.util.t<String, Float>> {
        a() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(androidx.core.util.t<String, Float> tVar, androidx.core.util.t<String, Float> tVar2) {
            float fFloatValue = tVar.f18938b.floatValue();
            float fFloatValue2 = tVar2.f18938b.floatValue();
            if (fFloatValue2 > fFloatValue) {
                return 1;
            }
            return fFloatValue > fFloatValue2 ? -1 : 0;
        }
    }

    public interface b {
        void a(float f7);
    }

    public void a(b bVar) {
        this.f33929b.add(bVar);
    }

    public void b() {
        this.f33930c.clear();
    }

    public List<androidx.core.util.t<String, Float>> c() {
        if (!this.f33928a) {
            return Collections.emptyList();
        }
        ArrayList arrayList = new ArrayList(this.f33930c.size());
        for (Map.Entry<String, com.airbnb.lottie.utils.h> entry : this.f33930c.entrySet()) {
            arrayList.add(new androidx.core.util.t(entry.getKey(), Float.valueOf(entry.getValue().b())));
        }
        Collections.sort(arrayList, this.f33931d);
        return arrayList;
    }

    public void d() {
        if (this.f33928a) {
            List<androidx.core.util.t<String, Float>> listC = c();
            Log.d(C2176e.f35804b, "Render times:");
            for (int i7 = 0; i7 < listC.size(); i7++) {
                androidx.core.util.t<String, Float> tVar = listC.get(i7);
                Log.d(C2176e.f35804b, String.format("\t\t%30s:%.2f", tVar.f18937a, tVar.f18938b));
            }
        }
    }

    public void e(String str, float f7) {
        if (this.f33928a) {
            com.airbnb.lottie.utils.h hVar = this.f33930c.get(str);
            if (hVar == null) {
                hVar = new com.airbnb.lottie.utils.h();
                this.f33930c.put(str, hVar);
            }
            hVar.a(f7);
            if (str.equals("__container")) {
                Iterator<b> it = this.f33929b.iterator();
                while (it.hasNext()) {
                    it.next().a(f7);
                }
            }
        }
    }

    public void f(b bVar) {
        this.f33929b.remove(bVar);
    }

    void g(boolean z7) {
        this.f33928a = z7;
    }
}
