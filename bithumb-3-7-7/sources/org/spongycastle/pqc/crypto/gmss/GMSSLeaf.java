package org.spongycastle.pqc.crypto.gmss;

import org.spongycastle.crypto.Digest;
import org.spongycastle.pqc.crypto.gmss.util.GMSSRandom;
import org.spongycastle.util.Arrays;
import org.spongycastle.util.encoders.Hex;

/* JADX INFO: loaded from: classes6.dex */
public class GMSSLeaf {
    private byte[] concHashs;
    private GMSSRandom gmssRandom;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f154580i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f154581j;
    private int keysize;
    private byte[] leaf;
    private int mdsize;
    private Digest messDigestOTS;
    byte[] privateKeyOTS;
    private byte[] seed;
    private int steps;
    private int two_power_w;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f154582w;

    public GMSSLeaf(Digest digest, byte[][] bArr, int[] iArr) {
        this.f154580i = iArr[0];
        this.f154581j = iArr[1];
        this.steps = iArr[2];
        this.f154582w = iArr[3];
        this.messDigestOTS = digest;
        this.gmssRandom = new GMSSRandom(digest);
        int digestSize = this.messDigestOTS.getDigestSize();
        this.mdsize = digestSize;
        int iCeil = (int) Math.ceil(((double) (digestSize << 3)) / ((double) this.f154582w));
        this.keysize = iCeil + ((int) Math.ceil(((double) getLog((iCeil << this.f154582w) + 1)) / ((double) this.f154582w)));
        this.two_power_w = 1 << this.f154582w;
        this.privateKeyOTS = bArr[0];
        this.seed = bArr[1];
        this.concHashs = bArr[2];
        this.leaf = bArr[3];
    }

    private int getLog(int i7) {
        int i8 = 1;
        int i9 = 2;
        while (i9 < i7) {
            i9 <<= 1;
            i8++;
        }
        return i8;
    }

    private void updateLeafCalc() {
        byte[] bArr = new byte[this.messDigestOTS.getDigestSize()];
        for (int i7 = 0; i7 < this.steps + 10000; i7++) {
            int i8 = this.f154580i;
            if (i8 == this.keysize && this.f154581j == this.two_power_w - 1) {
                Digest digest = this.messDigestOTS;
                byte[] bArr2 = this.concHashs;
                digest.update(bArr2, 0, bArr2.length);
                byte[] bArr3 = new byte[this.messDigestOTS.getDigestSize()];
                this.leaf = bArr3;
                this.messDigestOTS.doFinal(bArr3, 0);
                return;
            }
            if (i8 == 0 || this.f154581j == this.two_power_w - 1) {
                this.f154580i = i8 + 1;
                this.f154581j = 0;
                this.privateKeyOTS = this.gmssRandom.nextSeed(this.seed);
            } else {
                Digest digest2 = this.messDigestOTS;
                byte[] bArr4 = this.privateKeyOTS;
                digest2.update(bArr4, 0, bArr4.length);
                this.privateKeyOTS = bArr;
                this.messDigestOTS.doFinal(bArr, 0);
                int i9 = this.f154581j + 1;
                this.f154581j = i9;
                if (i9 == this.two_power_w - 1) {
                    byte[] bArr5 = this.privateKeyOTS;
                    byte[] bArr6 = this.concHashs;
                    int i10 = this.mdsize;
                    System.arraycopy(bArr5, 0, bArr6, (this.f154580i - 1) * i10, i10);
                }
            }
        }
        throw new IllegalStateException("unable to updateLeaf in steps: " + this.steps + " " + this.f154580i + " " + this.f154581j);
    }

    public byte[] getLeaf() {
        return Arrays.clone(this.leaf);
    }

    public byte[][] getStatByte() {
        int i7 = this.mdsize;
        byte[][] bArr = {new byte[i7], new byte[i7], new byte[this.keysize * i7], new byte[i7]};
        bArr[0] = this.privateKeyOTS;
        bArr[1] = this.seed;
        bArr[2] = this.concHashs;
        bArr[3] = this.leaf;
        return bArr;
    }

    public int[] getStatInt() {
        return new int[]{this.f154580i, this.f154581j, this.steps, this.f154582w};
    }

    void initLeafCalc(byte[] bArr) {
        this.f154580i = 0;
        this.f154581j = 0;
        byte[] bArr2 = new byte[this.mdsize];
        System.arraycopy(bArr, 0, bArr2, 0, this.seed.length);
        this.seed = this.gmssRandom.nextSeed(bArr2);
    }

    GMSSLeaf nextLeaf() {
        GMSSLeaf gMSSLeaf = new GMSSLeaf(this);
        gMSSLeaf.updateLeafCalc();
        return gMSSLeaf;
    }

    public String toString() {
        String str = "";
        for (int i7 = 0; i7 < 4; i7++) {
            str = str + getStatInt()[i7] + " ";
        }
        String str2 = str + " " + this.mdsize + " " + this.keysize + " " + this.two_power_w + " ";
        byte[][] statByte = getStatByte();
        for (int i8 = 0; i8 < 4; i8++) {
            str2 = statByte[i8] != null ? str2 + new String(Hex.encode(statByte[i8])) + " " : str2 + "null ";
        }
        return str2;
    }

    GMSSLeaf(Digest digest, int i7, int i8) {
        this.f154582w = i7;
        this.messDigestOTS = digest;
        this.gmssRandom = new GMSSRandom(digest);
        int digestSize = this.messDigestOTS.getDigestSize();
        this.mdsize = digestSize;
        double d7 = i7;
        int iCeil = (int) Math.ceil(((double) (digestSize << 3)) / d7);
        int iCeil2 = iCeil + ((int) Math.ceil(((double) getLog((iCeil << i7) + 1)) / d7));
        this.keysize = iCeil2;
        int i9 = 1 << i7;
        this.two_power_w = i9;
        this.steps = (int) Math.ceil(((double) ((((i9 - 1) * iCeil2) + 1) + iCeil2)) / ((double) i8));
        int i10 = this.mdsize;
        this.seed = new byte[i10];
        this.leaf = new byte[i10];
        this.privateKeyOTS = new byte[i10];
        this.concHashs = new byte[i10 * this.keysize];
    }

    public GMSSLeaf(Digest digest, int i7, int i8, byte[] bArr) {
        this.f154582w = i7;
        this.messDigestOTS = digest;
        this.gmssRandom = new GMSSRandom(digest);
        int digestSize = this.messDigestOTS.getDigestSize();
        this.mdsize = digestSize;
        double d7 = i7;
        int iCeil = (int) Math.ceil(((double) (digestSize << 3)) / d7);
        int iCeil2 = iCeil + ((int) Math.ceil(((double) getLog((iCeil << i7) + 1)) / d7));
        this.keysize = iCeil2;
        int i9 = 1 << i7;
        this.two_power_w = i9;
        this.steps = (int) Math.ceil(((double) ((((i9 - 1) * iCeil2) + 1) + iCeil2)) / ((double) i8));
        int i10 = this.mdsize;
        this.seed = new byte[i10];
        this.leaf = new byte[i10];
        this.privateKeyOTS = new byte[i10];
        this.concHashs = new byte[i10 * this.keysize];
        initLeafCalc(bArr);
    }

    private GMSSLeaf(GMSSLeaf gMSSLeaf) {
        this.messDigestOTS = gMSSLeaf.messDigestOTS;
        this.mdsize = gMSSLeaf.mdsize;
        this.keysize = gMSSLeaf.keysize;
        this.gmssRandom = gMSSLeaf.gmssRandom;
        this.leaf = Arrays.clone(gMSSLeaf.leaf);
        this.concHashs = Arrays.clone(gMSSLeaf.concHashs);
        this.f154580i = gMSSLeaf.f154580i;
        this.f154581j = gMSSLeaf.f154581j;
        this.two_power_w = gMSSLeaf.two_power_w;
        this.f154582w = gMSSLeaf.f154582w;
        this.steps = gMSSLeaf.steps;
        this.seed = Arrays.clone(gMSSLeaf.seed);
        this.privateKeyOTS = Arrays.clone(gMSSLeaf.privateKeyOTS);
    }
}
