package com.ahnlab.v3mobileplus.interfaces.parser.json;

import com.raonsecure.touchen.onepass.sdk.tokenmanager.biotoken.OPBioAuthKeyManager;
import java.io.IOException;
import java.io.Writer;

/* JADX INFO: loaded from: classes.dex */
public class u extends Writer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final StringBuilder f33575a;

    public u() {
        StringBuilder sb = new StringBuilder();
        this.f33575a = sb;
        ((Writer) this).lock = sb;
    }

    @Override // java.io.Writer, java.lang.Appendable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public u append(char c7) {
        write(c7);
        return this;
    }

    @Override // java.io.Writer, java.lang.Appendable
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public u append(CharSequence charSequence) {
        write(String.valueOf(charSequence));
        return this;
    }

    @Override // java.io.Writer, java.lang.Appendable
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public u append(CharSequence charSequence, int i7, int i8) {
        if (charSequence == null) {
            charSequence = OPBioAuthKeyManager.f123414o;
        }
        return append(charSequence.subSequence(i7, i8));
    }

    @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
    }

    @Override // java.io.Writer, java.io.Flushable
    public void flush() {
    }

    public String toString() {
        return this.f33575a.toString();
    }

    @Override // java.io.Writer
    public void write(int i7) {
        this.f33575a.append((char) i7);
    }

    @Override // java.io.Writer
    public void write(char[] cArr, int i7, int i8) {
        int i9;
        if (i7 < 0 || i7 > cArr.length || i8 < 0 || (i9 = i7 + i8) > cArr.length || i9 < 0) {
            throw new IndexOutOfBoundsException();
        }
        if (i8 == 0) {
            return;
        }
        this.f33575a.append(cArr, i7, i8);
    }

    public u(int i7) {
        StringBuilder sb = new StringBuilder(i7);
        this.f33575a = sb;
        ((Writer) this).lock = sb;
    }

    @Override // java.io.Writer
    public void write(String str) {
        this.f33575a.append(str);
    }

    @Override // java.io.Writer
    public void write(String str, int i7, int i8) {
        this.f33575a.append((CharSequence) str, i7, i8 + i7);
    }
}
