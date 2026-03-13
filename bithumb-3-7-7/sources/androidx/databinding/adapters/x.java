package androidx.databinding.adapters;

import android.annotation.TargetApi;
import android.widget.SearchView;
import androidx.annotation.b0;
import androidx.databinding.InterfaceC1872d;
import androidx.databinding.InterfaceC1875g;
import androidx.databinding.InterfaceC1876h;

/* JADX INFO: loaded from: classes.dex */
@b0({b0.a.LIBRARY})
@InterfaceC1876h({@InterfaceC1875g(attribute = "android:onQueryTextFocusChange", method = "setOnQueryTextFocusChangeListener", type = SearchView.class), @InterfaceC1875g(attribute = "android:onSearchClick", method = "setOnSearchClickListener", type = SearchView.class), @InterfaceC1875g(attribute = "android:onClose", method = "setOnCloseListener", type = SearchView.class)})
public class x {

    class a implements SearchView.OnQueryTextListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ d f20036a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ c f20037b;

        a(d dVar, c cVar) {
            this.f20036a = dVar;
            this.f20037b = cVar;
        }

        @Override // android.widget.SearchView.OnQueryTextListener
        public boolean onQueryTextChange(String str) {
            c cVar = this.f20037b;
            if (cVar != null) {
                return cVar.onQueryTextChange(str);
            }
            return false;
        }

        @Override // android.widget.SearchView.OnQueryTextListener
        public boolean onQueryTextSubmit(String str) {
            d dVar = this.f20036a;
            if (dVar != null) {
                return dVar.onQueryTextSubmit(str);
            }
            return false;
        }
    }

    class b implements SearchView.OnSuggestionListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ f f20038a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ e f20039b;

        b(f fVar, e eVar) {
            this.f20038a = fVar;
            this.f20039b = eVar;
        }

        @Override // android.widget.SearchView.OnSuggestionListener
        public boolean onSuggestionClick(int i7) {
            e eVar = this.f20039b;
            if (eVar != null) {
                return eVar.onSuggestionClick(i7);
            }
            return false;
        }

        @Override // android.widget.SearchView.OnSuggestionListener
        public boolean onSuggestionSelect(int i7) {
            f fVar = this.f20038a;
            if (fVar != null) {
                return fVar.onSuggestionSelect(i7);
            }
            return false;
        }
    }

    @TargetApi(11)
    public interface c {
        boolean onQueryTextChange(String str);
    }

    @TargetApi(11)
    public interface d {
        boolean onQueryTextSubmit(String str);
    }

    @TargetApi(11)
    public interface e {
        boolean onSuggestionClick(int i7);
    }

    @TargetApi(11)
    public interface f {
        boolean onSuggestionSelect(int i7);
    }

    @InterfaceC1872d(requireAll = false, value = {"android:onQueryTextSubmit", "android:onQueryTextChange"})
    public static void a(SearchView searchView, d dVar, c cVar) {
        if (dVar == null && cVar == null) {
            searchView.setOnQueryTextListener(null);
        } else {
            searchView.setOnQueryTextListener(new a(dVar, cVar));
        }
    }

    @InterfaceC1872d(requireAll = false, value = {"android:onSuggestionSelect", "android:onSuggestionClick"})
    public static void b(SearchView searchView, f fVar, e eVar) {
        if (fVar == null && eVar == null) {
            searchView.setOnSuggestionListener(null);
        } else {
            searchView.setOnSuggestionListener(new b(fVar, eVar));
        }
    }
}
