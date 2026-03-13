package com.google.android.play.core.splitcompat;

import androidx.annotation.NonNull;
import java.io.File;

/* JADX INFO: loaded from: classes4.dex */
final class d extends u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final File f101192a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f101193b;

    d(File file, String str) {
        if (file == null) {
            throw new NullPointerException("Null splitFile");
        }
        this.f101192a = file;
        if (str == null) {
            throw new NullPointerException("Null splitId");
        }
        this.f101193b = str;
    }

    @Override // com.google.android.play.core.splitcompat.u
    @NonNull
    final File a() {
        return this.f101192a;
    }

    @Override // com.google.android.play.core.splitcompat.u
    @NonNull
    final String b() {
        return this.f101193b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof u) {
            u uVar = (u) obj;
            if (this.f101192a.equals(uVar.a()) && this.f101193b.equals(uVar.b())) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((this.f101192a.hashCode() ^ 1000003) * 1000003) ^ this.f101193b.hashCode();
    }

    public final String toString() {
        String string = this.f101192a.toString();
        String str = this.f101193b;
        StringBuilder sb = new StringBuilder(string.length() + 35 + str.length());
        sb.append("SplitFileInfo{splitFile=");
        sb.append(string);
        sb.append(", splitId=");
        sb.append(str);
        sb.append("}");
        return sb.toString();
    }
}
