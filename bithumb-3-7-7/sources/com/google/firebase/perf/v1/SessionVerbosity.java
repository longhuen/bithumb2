package com.google.firebase.perf.v1;

import com.google.protobuf.C6619o0;

/* JADX INFO: loaded from: classes4.dex */
public enum SessionVerbosity implements C6619o0.c {
    SESSION_VERBOSITY_NONE(0),
    GAUGES_AND_SYSTEM_EVENTS(1);

    public static final int GAUGES_AND_SYSTEM_EVENTS_VALUE = 1;
    public static final int SESSION_VERBOSITY_NONE_VALUE = 0;
    private static final C6619o0.d<SessionVerbosity> internalValueMap = new C6619o0.d<SessionVerbosity>() { // from class: com.google.firebase.perf.v1.SessionVerbosity.1
        @Override // com.google.protobuf.C6619o0.d
        public SessionVerbosity findValueByNumber(int i7) {
            return SessionVerbosity.forNumber(i7);
        }
    };
    private final int value;

    private static final class SessionVerbosityVerifier implements C6619o0.e {
        static final C6619o0.e INSTANCE = new SessionVerbosityVerifier();

        private SessionVerbosityVerifier() {
        }

        @Override // com.google.protobuf.C6619o0.e
        public boolean isInRange(int i7) {
            return SessionVerbosity.forNumber(i7) != null;
        }
    }

    SessionVerbosity(int i7) {
        this.value = i7;
    }

    public static SessionVerbosity forNumber(int i7) {
        if (i7 == 0) {
            return SESSION_VERBOSITY_NONE;
        }
        if (i7 != 1) {
            return null;
        }
        return GAUGES_AND_SYSTEM_EVENTS;
    }

    public static C6619o0.d<SessionVerbosity> internalGetValueMap() {
        return internalValueMap;
    }

    public static C6619o0.e internalGetVerifier() {
        return SessionVerbosityVerifier.INSTANCE;
    }

    @Override // com.google.protobuf.C6619o0.c
    public final int getNumber() {
        return this.value;
    }

    @Deprecated
    public static SessionVerbosity valueOf(int i7) {
        return forNumber(i7);
    }
}
