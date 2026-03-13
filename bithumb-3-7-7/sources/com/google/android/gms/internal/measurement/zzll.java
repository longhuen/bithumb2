package com.google.android.gms.internal.measurement;

import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
public class zzll extends IOException {
    public zzll(String str) {
        super(str);
    }

    static zzlk a() {
        return new zzlk("Protocol message tag had invalid wire type.");
    }

    static zzll b() {
        return new zzll("Protocol message contained an invalid tag (zero).");
    }

    static zzll c() {
        return new zzll("Protocol message had invalid UTF-8.");
    }

    static zzll d() {
        return new zzll("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
    }

    static zzll e() {
        return new zzll("Failed to parse the message.");
    }

    static zzll f() {
        return new zzll("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }
}
