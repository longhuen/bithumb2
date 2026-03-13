package androidx.databinding.adapters;

import android.widget.AbsListView;
import androidx.annotation.b0;
import androidx.databinding.InterfaceC1872d;
import androidx.databinding.InterfaceC1875g;
import androidx.databinding.InterfaceC1876h;

/* JADX INFO: renamed from: androidx.databinding.adapters.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@b0({b0.a.LIBRARY})
@InterfaceC1876h({@InterfaceC1875g(attribute = "android:listSelector", method = "setSelector", type = AbsListView.class), @InterfaceC1875g(attribute = "android:scrollingCache", method = "setScrollingCacheEnabled", type = AbsListView.class), @InterfaceC1875g(attribute = "android:smoothScrollbar", method = "setSmoothScrollbarEnabled", type = AbsListView.class), @InterfaceC1875g(attribute = "android:onMovedToScrapHeap", method = "setRecyclerListener", type = AbsListView.class)})
public class C1853a {

    /* JADX INFO: renamed from: androidx.databinding.adapters.a$a, reason: collision with other inner class name */
    class C0153a implements AbsListView.OnScrollListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ c f20006a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ b f20007b;

        C0153a(c cVar, b bVar) {
            this.f20006a = cVar;
            this.f20007b = bVar;
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScroll(AbsListView absListView, int i7, int i8, int i9) {
            b bVar = this.f20007b;
            if (bVar != null) {
                bVar.onScroll(absListView, i7, i8, i9);
            }
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScrollStateChanged(AbsListView absListView, int i7) {
            c cVar = this.f20006a;
            if (cVar != null) {
                cVar.onScrollStateChanged(absListView, i7);
            }
        }
    }

    /* JADX INFO: renamed from: androidx.databinding.adapters.a$b */
    public interface b {
        void onScroll(AbsListView absListView, int i7, int i8, int i9);
    }

    /* JADX INFO: renamed from: androidx.databinding.adapters.a$c */
    public interface c {
        void onScrollStateChanged(AbsListView absListView, int i7);
    }

    @InterfaceC1872d(requireAll = false, value = {"android:onScroll", "android:onScrollStateChanged"})
    public static void a(AbsListView absListView, b bVar, c cVar) {
        absListView.setOnScrollListener(new C0153a(cVar, bVar));
    }
}
