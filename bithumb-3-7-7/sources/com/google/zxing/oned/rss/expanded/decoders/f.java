package com.google.zxing.oned.rss.expanded.decoders;

import com.google.zxing.NotFoundException;

/* JADX INFO: loaded from: classes4.dex */
abstract class f extends i {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f104201d = 5;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int f104202e = 15;

    f(com.google.zxing.common.a aVar) {
        super(aVar);
    }

    @Override // com.google.zxing.oned.rss.expanded.decoders.j
    public String d() throws NotFoundException {
        if (c().l() != 60) {
            throw NotFoundException.a();
        }
        StringBuilder sb = new StringBuilder();
        f(sb, 5);
        j(sb, 45, 15);
        return sb.toString();
    }
}
