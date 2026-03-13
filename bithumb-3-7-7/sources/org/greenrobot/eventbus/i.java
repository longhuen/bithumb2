package org.greenrobot.eventbus;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
final class i {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final List<i> f151471d = new ArrayList();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    Object f151472a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    p f151473b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    i f151474c;

    private i(Object obj, p pVar) {
        this.f151472a = obj;
        this.f151473b = pVar;
    }

    static i a(p pVar, Object obj) {
        List<i> list = f151471d;
        synchronized (list) {
            try {
                int size = list.size();
                if (size <= 0) {
                    return new i(obj, pVar);
                }
                i iVarRemove = list.remove(size - 1);
                iVarRemove.f151472a = obj;
                iVarRemove.f151473b = pVar;
                iVarRemove.f151474c = null;
                return iVarRemove;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    static void b(i iVar) {
        iVar.f151472a = null;
        iVar.f151473b = null;
        iVar.f151474c = null;
        List<i> list = f151471d;
        synchronized (list) {
            try {
                if (list.size() < 10000) {
                    list.add(iVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
