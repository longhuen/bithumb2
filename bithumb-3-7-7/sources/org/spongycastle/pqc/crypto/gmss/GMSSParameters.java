package org.spongycastle.pqc.crypto.gmss;

import org.spongycastle.util.Arrays;

/* JADX INFO: loaded from: classes6.dex */
public class GMSSParameters {

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private int[] f154583K;
    private int[] heightOfTrees;
    private int numOfLayers;
    private int[] winternitzParameter;

    public GMSSParameters(int i7, int[] iArr, int[] iArr2, int[] iArr3) throws IllegalArgumentException {
        init(i7, iArr, iArr2, iArr3);
    }

    private void init(int i7, int[] iArr, int[] iArr2, int[] iArr3) throws IllegalArgumentException {
        String str;
        boolean z7;
        this.numOfLayers = i7;
        if (i7 == iArr2.length && i7 == iArr.length && i7 == iArr3.length) {
            z7 = true;
            str = "";
        } else {
            str = "Unexpected parameterset format";
            z7 = false;
        }
        for (int i8 = 0; i8 < this.numOfLayers; i8++) {
            int i9 = iArr3[i8];
            if (i9 < 2 || (iArr[i8] - i9) % 2 != 0) {
                str = "Wrong parameter K (K >= 2 and H-K even required)!";
                z7 = false;
            }
            if (iArr[i8] < 4 || iArr2[i8] < 2) {
                str = "Wrong parameter H or w (H > 3 and w > 1 required)!";
                z7 = false;
            }
        }
        if (!z7) {
            throw new IllegalArgumentException(str);
        }
        this.heightOfTrees = Arrays.clone(iArr);
        this.winternitzParameter = Arrays.clone(iArr2);
        this.f154583K = Arrays.clone(iArr3);
    }

    public int[] getHeightOfTrees() {
        return Arrays.clone(this.heightOfTrees);
    }

    public int[] getK() {
        return Arrays.clone(this.f154583K);
    }

    public int getNumOfLayers() {
        return this.numOfLayers;
    }

    public int[] getWinternitzParameter() {
        return Arrays.clone(this.winternitzParameter);
    }

    public GMSSParameters(int i7) throws IllegalArgumentException {
        if (i7 <= 10) {
            init(1, new int[]{10}, new int[]{3}, new int[]{2});
        } else if (i7 <= 20) {
            init(2, new int[]{10, 10}, new int[]{5, 4}, new int[]{2, 2});
        } else {
            init(4, new int[]{10, 10, 10, 10}, new int[]{9, 9, 9, 3}, new int[]{2, 2, 2, 2});
        }
    }
}
