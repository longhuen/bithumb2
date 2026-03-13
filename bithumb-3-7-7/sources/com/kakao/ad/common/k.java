package com.kakao.ad.common;

import java.net.InetAddress;
import java.net.Socket;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class k extends SSLSocketFactory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final SSLSocketFactory f106502a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final k f106503b = new k();

    static {
        SSLContext context = SSLContext.getInstance("TLS");
        context.init(null, null, null);
        Intrinsics.h(context, "context");
        SSLSocketFactory socketFactory = context.getSocketFactory();
        Intrinsics.h(socketFactory, "context.socketFactory");
        f106502a = socketFactory;
    }

    private k() {
    }

    private final Socket a(Socket socket) {
        if (socket != null && (socket instanceof SSLSocket)) {
            ((SSLSocket) socket).setEnabledProtocols(new String[]{"TLSv1.1", "TLSv1.2"});
        }
        return socket;
    }

    @Override // javax.net.SocketFactory
    @Nullable
    public Socket createSocket() {
        return a(f106502a.createSocket());
    }

    @Override // javax.net.ssl.SSLSocketFactory
    @NotNull
    public String[] getDefaultCipherSuites() {
        String[] defaultCipherSuites = f106502a.getDefaultCipherSuites();
        Intrinsics.h(defaultCipherSuites, "factory.defaultCipherSuites");
        return defaultCipherSuites;
    }

    @Override // javax.net.ssl.SSLSocketFactory
    @NotNull
    public String[] getSupportedCipherSuites() {
        String[] supportedCipherSuites = f106502a.getSupportedCipherSuites();
        Intrinsics.h(supportedCipherSuites, "factory.supportedCipherSuites");
        return supportedCipherSuites;
    }

    @Override // javax.net.ssl.SSLSocketFactory
    @Nullable
    public Socket createSocket(@NotNull Socket s7, @NotNull String host, int i7, boolean z7) {
        Intrinsics.o(s7, "s");
        Intrinsics.o(host, "host");
        return a(f106502a.createSocket(s7, host, i7, z7));
    }

    @Override // javax.net.SocketFactory
    @Nullable
    public Socket createSocket(@NotNull String host, int i7) {
        Intrinsics.o(host, "host");
        return a(f106502a.createSocket(host, i7));
    }

    @Override // javax.net.SocketFactory
    @Nullable
    public Socket createSocket(@NotNull String host, int i7, @NotNull InetAddress localHost, int i8) {
        Intrinsics.o(host, "host");
        Intrinsics.o(localHost, "localHost");
        return a(f106502a.createSocket(host, i7, localHost, i8));
    }

    @Override // javax.net.SocketFactory
    @Nullable
    public Socket createSocket(@NotNull InetAddress host, int i7) {
        Intrinsics.o(host, "host");
        return a(f106502a.createSocket(host, i7));
    }

    @Override // javax.net.SocketFactory
    @Nullable
    public Socket createSocket(@NotNull InetAddress address, int i7, @NotNull InetAddress localAddress, int i8) {
        Intrinsics.o(address, "address");
        Intrinsics.o(localAddress, "localAddress");
        return a(f106502a.createSocket(address, i7, localAddress, i8));
    }
}
