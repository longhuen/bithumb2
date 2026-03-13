package androidx.webkit.internal;

import org.chromium.support_lib_boundary.WebResourceRequestBoundaryInterface;

/* JADX INFO: loaded from: classes.dex */
public class b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final WebResourceRequestBoundaryInterface f30191a;

    public b0(WebResourceRequestBoundaryInterface webResourceRequestBoundaryInterface) {
        this.f30191a = webResourceRequestBoundaryInterface;
    }

    public boolean a() {
        return this.f30191a.isRedirect();
    }
}
