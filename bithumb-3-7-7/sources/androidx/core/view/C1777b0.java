package androidx.core.view;

import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;

/* JADX INFO: renamed from: androidx.core.view.b0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C1777b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f19452a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f19453b;

    public C1777b0(@NonNull ViewGroup viewGroup) {
    }

    public int a() {
        return this.f19452a | this.f19453b;
    }

    public void b(@NonNull View view, @NonNull View view2, int i7) {
        c(view, view2, i7, 0);
    }

    public void c(@NonNull View view, @NonNull View view2, int i7, int i8) {
        if (i8 == 1) {
            this.f19453b = i7;
        } else {
            this.f19452a = i7;
        }
    }

    public void d(@NonNull View view) {
        e(view, 0);
    }

    public void e(@NonNull View view, int i7) {
        if (i7 == 1) {
            this.f19453b = 0;
        } else {
            this.f19452a = 0;
        }
    }
}
