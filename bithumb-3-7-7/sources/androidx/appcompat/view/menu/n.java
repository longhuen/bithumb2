package androidx.appcompat.view.menu;

import android.content.Context;
import android.os.Parcelable;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.b0;

/* JADX INFO: loaded from: classes.dex */
@b0({b0.a.LIBRARY_GROUP_PREFIX})
public interface n {

    public interface a {
        void a(@NonNull g gVar, boolean z7);

        boolean b(@NonNull g gVar);
    }

    void a(g gVar, boolean z7);

    boolean d(g gVar, j jVar);

    void e(a aVar);

    void f(Parcelable parcelable);

    boolean g(s sVar);

    int getId();

    o h(ViewGroup viewGroup);

    Parcelable i();

    void j(boolean z7);

    boolean k();

    boolean l(g gVar, j jVar);

    void m(Context context, g gVar);
}
