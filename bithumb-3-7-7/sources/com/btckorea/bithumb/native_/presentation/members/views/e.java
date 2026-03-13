package com.btckorea.bithumb.native_.presentation.members.views;

import java.util.regex.Pattern;
import v1.C8255c;

/* JADX INFO: loaded from: classes3.dex */
public final class e extends g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Pattern f76825a = Pattern.compile(C8255c.f160550o);

    @Override // com.btckorea.bithumb.native_.presentation.members.views.g
    public boolean a(char c7) {
        return this.f76825a.matcher(String.valueOf(c7)).matches();
    }

    public final Pattern b() {
        return this.f76825a;
    }
}
