package com.raonsecure.common.http;

import com.raonsecure.common.context.struct.CertInfo;
import java.io.IOException;
import java.net.InetAddress;
import java.net.Socket;
import java.security.KeyManagementException;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.security.UnrecoverableKeyException;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;

/* JADX INFO: loaded from: classes4.dex */
public class pat_o extends SSLSocketFactory {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private SSLContext f122122x;

    public pat_o(pat_v pat_vVar, String str) throws NoSuchAlgorithmException, UnrecoverableKeyException, KeyManagementException, KeyStoreException {
        this.f122122x = null;
        SSLContext sSLContext = SSLContext.getInstance(CertInfo.m(" ='"));
        this.f122122x = sSLContext;
        sSLContext.init(null, new TrustManager[]{pat_vVar}, new SecureRandom());
    }

    @Override // javax.net.ssl.SSLSocketFactory
    public Socket createSocket(Socket socket, String str, int i7, boolean z7) throws IOException {
        return this.f122122x.getSocketFactory().createSocket(socket, str, i7, z7);
    }

    @Override // javax.net.ssl.SSLSocketFactory
    public String[] getDefaultCipherSuites() {
        return null;
    }

    @Override // javax.net.ssl.SSLSocketFactory
    public String[] getSupportedCipherSuites() {
        return null;
    }

    public SSLContext m() {
        return this.f122122x;
    }

    @Override // javax.net.SocketFactory
    public Socket createSocket(String str, int i7) throws IOException {
        return this.f122122x.getSocketFactory().createSocket(str, i7);
    }

    @Override // javax.net.SocketFactory
    public Socket createSocket(InetAddress inetAddress, int i7) throws IOException {
        return this.f122122x.getSocketFactory().createSocket(inetAddress, i7);
    }

    @Override // javax.net.SocketFactory
    public Socket createSocket(String str, int i7, InetAddress inetAddress, int i8) throws IOException {
        return this.f122122x.getSocketFactory().createSocket(str, i7, inetAddress, i8);
    }

    @Override // javax.net.SocketFactory
    public Socket createSocket(InetAddress inetAddress, int i7, InetAddress inetAddress2, int i8) throws IOException {
        return this.f122122x.getSocketFactory().createSocket(inetAddress, i7, inetAddress2, i8);
    }
}
