package com.posicube.idcr.types;

import com.posicube.idcr.exception.OCRInvalidGpuPolicyException;
import com.xshield.dc;

/* JADX INFO: loaded from: classes4.dex */
public enum GpuPolicy {
    ASCENDING(0),
    DESCENDING(1),
    MEM_LARGEST(2),
    TEMPERATURE(3);

    private int value;

    GpuPolicy(int i7) {
        this.value = i7;
    }

    public static GpuPolicy fromSystemProperty(String str) throws OCRInvalidGpuPolicyException {
        String strM997 = dc.m997(-719817443);
        String property = System.getProperty(str, "");
        if (property.trim().isEmpty()) {
            return MEM_LARGEST;
        }
        try {
            int i7 = Integer.parseInt(property.trim());
            if (i7 >= 0 && i7 <= 3) {
                return valueOf(i7);
            }
            throw new OCRInvalidGpuPolicyException(strM997 + property + ". Valid range is 0 to 3.");
        } catch (NumberFormatException unused) {
            throw new OCRInvalidGpuPolicyException(strM997 + property);
        }
    }

    public int value() {
        return this.value;
    }

    public static GpuPolicy valueOf(int i7) throws OCRInvalidGpuPolicyException {
        for (GpuPolicy gpuPolicy : values()) {
            if (gpuPolicy.value() == i7) {
                return gpuPolicy;
            }
        }
        throw new OCRInvalidGpuPolicyException(dc.m991(-621528858) + i7);
    }
}
