package org.spongycastle.crypto.tls;

/* JADX INFO: loaded from: classes6.dex */
public class HeartbeatMessageType {
    public static final short heartbeat_request = 1;
    public static final short heartbeat_response = 2;

    public static boolean isValid(short s7) {
        return s7 >= 1 && s7 <= 2;
    }
}
