package com.journeyapps.barcodescanner.camera;

import android.graphics.Rect;
import android.util.Log;
import com.journeyapps.barcodescanner.o;
import com.xshield.dc;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public abstract class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f106321a = "m";

    class a implements Comparator<o> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ o f106322a;

        a(o oVar) {
            this.f106322a = oVar;
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(o oVar, o oVar2) {
            return Float.compare(m.this.c(oVar2, this.f106322a), m.this.c(oVar, this.f106322a));
        }
    }

    public List<o> a(List<o> list, o oVar) {
        if (oVar == null) {
            return list;
        }
        Collections.sort(list, new a(oVar));
        return list;
    }

    public o b(List<o> list, o oVar) {
        List<o> listA = a(list, oVar);
        String str = f106321a;
        Log.i(str, dc.m986(1246868704) + oVar);
        Log.i(str, dc.m986(1246869272) + listA);
        return listA.get(0);
    }

    protected float c(o oVar, o oVar2) {
        return 0.5f;
    }

    public abstract Rect d(o oVar, o oVar2);
}
