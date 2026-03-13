package com.google.firebase.perf.v1;

import com.google.protobuf.I0;

/* JADX INFO: loaded from: classes4.dex */
public interface CpuMetricReadingOrBuilder extends I0 {
    long getClientTimeUs();

    long getSystemTimeUs();

    long getUserTimeUs();

    boolean hasClientTimeUs();

    boolean hasSystemTimeUs();

    boolean hasUserTimeUs();
}
