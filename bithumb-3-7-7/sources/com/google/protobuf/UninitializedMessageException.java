package com.google.protobuf;

import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class UninitializedMessageException extends RuntimeException {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final long f102787b = -7466929953374883507L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<String> f102788a;

    public UninitializedMessageException(H0 h02) {
        super("Message was missing required fields.  (Lite runtime could not determine which fields were missing).");
        this.f102788a = null;
    }

    private static String b(List<String> list) {
        StringBuilder sb = new StringBuilder("Message missing required fields: ");
        boolean z7 = true;
        for (String str : list) {
            if (z7) {
                z7 = false;
            } else {
                sb.append(", ");
            }
            sb.append(str);
        }
        return sb.toString();
    }

    public InvalidProtocolBufferException a() {
        return new InvalidProtocolBufferException(getMessage());
    }

    public List<String> c() {
        return Collections.unmodifiableList(this.f102788a);
    }

    public UninitializedMessageException(List<String> list) {
        super(b(list));
        this.f102788a = list;
    }
}
