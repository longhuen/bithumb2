package org.spongycastle.crypto.tls;

/* JADX INFO: loaded from: classes6.dex */
class DTLSEpoch {
    private final TlsCipher cipher;
    private final int epoch;
    private final DTLSReplayWindow replayWindow = new DTLSReplayWindow();
    private long sequenceNumber = 0;

    DTLSEpoch(int i7, TlsCipher tlsCipher) {
        if (i7 < 0) {
            throw new IllegalArgumentException("'epoch' must be >= 0");
        }
        if (tlsCipher == null) {
            throw new IllegalArgumentException("'cipher' cannot be null");
        }
        this.epoch = i7;
        this.cipher = tlsCipher;
    }

    long allocateSequenceNumber() {
        long j7 = this.sequenceNumber;
        this.sequenceNumber = 1 + j7;
        return j7;
    }

    TlsCipher getCipher() {
        return this.cipher;
    }

    int getEpoch() {
        return this.epoch;
    }

    DTLSReplayWindow getReplayWindow() {
        return this.replayWindow;
    }

    long getSequenceNumber() {
        return this.sequenceNumber;
    }
}
