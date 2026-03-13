package org.spongycastle.jcajce.provider.config;

import javax.crypto.spec.DHParameterSpec;
import org.spongycastle.jce.spec.ECParameterSpec;

/* JADX INFO: loaded from: classes6.dex */
public interface ProviderConfiguration {
    DHParameterSpec getDHDefaultParameters(int i7);

    ECParameterSpec getEcImplicitlyCa();
}
