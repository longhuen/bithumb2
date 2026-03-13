package com.google.firebase.perf.v1;

import com.google.protobuf.I0;

/* JADX INFO: loaded from: classes4.dex */
public interface AndroidMemoryReadingOrBuilder extends I0 {
    long getClientTimeUs();

    int getUsedAppJavaHeapMemoryKb();

    boolean hasClientTimeUs();

    boolean hasUsedAppJavaHeapMemoryKb();
}
