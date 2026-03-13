package com.google.firebase.perf.util;

import okhttp3.internal.ws.e;

/* JADX INFO: loaded from: classes4.dex */
public enum StorageUnit {
    TERABYTES(1099511627776L) { // from class: com.google.firebase.perf.util.StorageUnit.1
        @Override // com.google.firebase.perf.util.StorageUnit
        public long convert(long j7, StorageUnit storageUnit) {
            return storageUnit.toTerabytes(j7);
        }
    },
    GIGABYTES(1073741824) { // from class: com.google.firebase.perf.util.StorageUnit.2
        @Override // com.google.firebase.perf.util.StorageUnit
        public long convert(long j7, StorageUnit storageUnit) {
            return storageUnit.toGigabytes(j7);
        }
    },
    MEGABYTES(1048576) { // from class: com.google.firebase.perf.util.StorageUnit.3
        @Override // com.google.firebase.perf.util.StorageUnit
        public long convert(long j7, StorageUnit storageUnit) {
            return storageUnit.toMegabytes(j7);
        }
    },
    KILOBYTES(e.f150378D) { // from class: com.google.firebase.perf.util.StorageUnit.4
        @Override // com.google.firebase.perf.util.StorageUnit
        public long convert(long j7, StorageUnit storageUnit) {
            return storageUnit.toKilobytes(j7);
        }
    },
    BYTES(1) { // from class: com.google.firebase.perf.util.StorageUnit.5
        @Override // com.google.firebase.perf.util.StorageUnit
        public long convert(long j7, StorageUnit storageUnit) {
            return storageUnit.toBytes(j7);
        }
    };

    long numBytes;

    public abstract long convert(long j7, StorageUnit storageUnit);

    public long toBytes(long j7) {
        return j7 * this.numBytes;
    }

    public long toGigabytes(long j7) {
        return (j7 * this.numBytes) / GIGABYTES.numBytes;
    }

    public long toKilobytes(long j7) {
        return (j7 * this.numBytes) / KILOBYTES.numBytes;
    }

    public long toMegabytes(long j7) {
        return (j7 * this.numBytes) / MEGABYTES.numBytes;
    }

    public long toTerabytes(long j7) {
        return (j7 * this.numBytes) / TERABYTES.numBytes;
    }

    StorageUnit(long j7) {
        this.numBytes = j7;
    }
}
