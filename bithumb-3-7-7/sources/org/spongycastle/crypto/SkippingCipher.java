package org.spongycastle.crypto;

/* JADX INFO: loaded from: classes6.dex */
public interface SkippingCipher {
    long getPosition();

    long seekTo(long j7);

    long skip(long j7);
}
