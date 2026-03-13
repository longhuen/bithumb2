package androidx.webkit.internal;

import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;

/* JADX INFO: loaded from: classes.dex */
public class c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private WebSettingsBoundaryInterface f30192a;

    public c0(WebSettingsBoundaryInterface webSettingsBoundaryInterface) {
        this.f30192a = webSettingsBoundaryInterface;
    }

    public int a() {
        return this.f30192a.getDisabledActionModeMenuItems();
    }

    public int b() {
        return this.f30192a.getForceDark();
    }

    public int c() {
        return this.f30192a.getForceDarkBehavior();
    }

    public boolean d() {
        return this.f30192a.getOffscreenPreRaster();
    }

    public boolean e() {
        return this.f30192a.getSafeBrowsingEnabled();
    }

    public void f(int i7) {
        this.f30192a.setDisabledActionModeMenuItems(i7);
    }

    public void g(int i7) {
        this.f30192a.setForceDark(i7);
    }

    public void h(int i7) {
        this.f30192a.setForceDarkBehavior(i7);
    }

    public void i(boolean z7) {
        this.f30192a.setOffscreenPreRaster(z7);
    }

    public void j(boolean z7) {
        this.f30192a.setSafeBrowsingEnabled(z7);
    }

    public void k(boolean z7) {
        this.f30192a.setWillSuppressErrorPage(z7);
    }

    public boolean l() {
        return this.f30192a.getWillSuppressErrorPage();
    }
}
