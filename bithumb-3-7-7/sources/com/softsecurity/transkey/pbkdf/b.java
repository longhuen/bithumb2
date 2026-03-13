package com.softsecurity.transkey.pbkdf;

import java.io.UnsupportedEncodingException;
import java.security.GeneralSecurityException;
import javax.crypto.Cipher;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: classes5.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected SecretKeySpec f127074a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected Cipher f127075b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected SecretKeySpec f127076c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected Mac f127077d;

    public abstract int a();

    public abstract int b();

    public abstract b c();

    public abstract String d();

    public abstract void e(String str, int i7) throws GeneralSecurityException, UnsupportedEncodingException;

    public abstract void f(SecretKeySpec secretKeySpec, SecretKeySpec secretKeySpec2) throws GeneralSecurityException, UnsupportedEncodingException;

    public abstract void g(byte[] bArr) throws GeneralSecurityException, UnsupportedEncodingException;

    public abstract boolean h();
}
