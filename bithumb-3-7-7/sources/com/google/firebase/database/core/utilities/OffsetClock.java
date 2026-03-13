package com.google.firebase.database.core.utilities;

/* JADX INFO: loaded from: classes4.dex */
public class OffsetClock implements Clock {
    private final Clock baseClock;
    private long offset;

    public OffsetClock(Clock clock, long j7) {
        this.baseClock = clock;
        this.offset = j7;
    }

    @Override // com.google.firebase.database.core.utilities.Clock
    public long millis() {
        return this.baseClock.millis() + this.offset;
    }

    public void setOffset(long j7) {
        this.offset = j7;
    }
}
