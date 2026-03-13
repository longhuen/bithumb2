package com.raonsecure.common.crypto;

import com.raonsecure.common.error.OPException;

/* JADX INFO: loaded from: classes4.dex */
public class OPSha256 {
    public static byte[] digest(byte[] bArr) throws OPException {
        return OPCryptoHelper.hashWithSHA256(bArr);
    }
}
