package com.raon.fido.uaf.metadata;

import com.raon.fido.client.asm.protocol.StatusCode;
import com.raon.fido.uaf.application.DiscoveryData;
import com.raon.gson.GsonBuilder;
import com.raon.gson.JsonSyntaxException;
import com.xshield.dc;

/* JADX INFO: loaded from: classes4.dex */
public class VerificationMethodDescriptor {
    private BiometricAccuracyDescriptor baDesc;
    private CodeAccuracyDescriptor caDesc;
    private PatternAccuracyDescriptor paDesc;
    private int userVerification;

    /* JADX INFO: renamed from: c, reason: collision with other method in class */
    public static String m309c(String str) {
        int length = str.length();
        char[] cArr = new char[length];
        int i7 = length - 1;
        while (i7 >= 0) {
            int i8 = i7 - 1;
            cArr[i7] = (char) (str.charAt(i7) ^ 11);
            if (i8 < 0) {
                break;
            }
            i7 -= 2;
            cArr[i8] = (char) (str.charAt(i8) ^ 'j');
        }
        return new String(cArr);
    }

    public String toString() {
        StringBuilder sbInsert = new StringBuilder().insert(0, DiscoveryData.c(dc.m998(2051815703)));
        sbInsert.append(this.userVerification);
        sbInsert.append(StatusCode.c("j\u0004%E\u0002A5G{"));
        sbInsert.append(this.caDesc);
        sbInsert.append(DiscoveryData.c(":\u001ct]RYe_+"));
        sbInsert.append(this.baDesc);
        sbInsert.append(StatusCode.c("j\u00046E\u0002A5G{"));
        sbInsert.append(this.paDesc);
        sbInsert.append(DiscoveryData.c(dc.m986(1246759712)));
        return sbInsert.toString();
    }

    public static VerificationMethodDescriptor c(String str) throws Exception {
        try {
            return (VerificationMethodDescriptor) new GsonBuilder().setPrettyPrinting().create().fromJson(str, VerificationMethodDescriptor.class);
        } catch (JsonSyntaxException unused) {
            throw new Exception(StatusCode.c("n\u0015k\b\u0004뭾잴얲열f였뤞갤f재윊"));
        }
    }

    /* JADX INFO: renamed from: c, reason: collision with other method in class */
    public BiometricAccuracyDescriptor m310c() {
        return this.baDesc;
    }

    /* JADX INFO: renamed from: c, reason: collision with other method in class */
    public CodeAccuracyDescriptor m311c() {
        return this.caDesc;
    }

    /* JADX INFO: renamed from: c, reason: collision with other method in class */
    public PatternAccuracyDescriptor m312c() {
        return this.paDesc;
    }

    public int c() {
        return this.userVerification;
    }

    public void c(BiometricAccuracyDescriptor biometricAccuracyDescriptor) {
        this.baDesc = biometricAccuracyDescriptor;
    }

    public void c(CodeAccuracyDescriptor codeAccuracyDescriptor) {
        this.caDesc = codeAccuracyDescriptor;
    }

    public void c(PatternAccuracyDescriptor patternAccuracyDescriptor) {
        this.paDesc = patternAccuracyDescriptor;
    }

    public void c(int i7) {
        this.userVerification = i7;
    }

    /* JADX INFO: renamed from: c, reason: collision with other method in class */
    public String m313c() {
        return new GsonBuilder().setPrettyPrinting().create().toJson(this);
    }
}
