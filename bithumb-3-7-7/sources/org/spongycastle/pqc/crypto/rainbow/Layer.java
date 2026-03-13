package org.spongycastle.pqc.crypto.rainbow;

import java.lang.reflect.Array;
import java.security.SecureRandom;
import kotlin.w0;
import org.spongycastle.pqc.crypto.rainbow.util.GF2Field;
import org.spongycastle.pqc.crypto.rainbow.util.RainbowUtil;
import org.spongycastle.util.Arrays;

/* JADX INFO: loaded from: classes6.dex */
public class Layer {
    private short[][][] coeff_alpha;
    private short[][][] coeff_beta;
    private short[] coeff_eta;
    private short[][] coeff_gamma;
    private int oi;
    private int vi;
    private int viNext;

    public Layer(byte b7, byte b8, short[][][] sArr, short[][][] sArr2, short[][] sArr3, short[] sArr4) {
        int i7 = b7 & w0.f144910d;
        this.vi = i7;
        int i8 = b8 & w0.f144910d;
        this.viNext = i8;
        this.oi = i8 - i7;
        this.coeff_alpha = sArr;
        this.coeff_beta = sArr2;
        this.coeff_gamma = sArr3;
        this.coeff_eta = sArr4;
    }

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof Layer)) {
            return false;
        }
        Layer layer = (Layer) obj;
        return this.vi == layer.getVi() && this.viNext == layer.getViNext() && this.oi == layer.getOi() && RainbowUtil.equals(this.coeff_alpha, layer.getCoeffAlpha()) && RainbowUtil.equals(this.coeff_beta, layer.getCoeffBeta()) && RainbowUtil.equals(this.coeff_gamma, layer.getCoeffGamma()) && RainbowUtil.equals(this.coeff_eta, layer.getCoeffEta());
    }

    public short[][][] getCoeffAlpha() {
        return this.coeff_alpha;
    }

    public short[][][] getCoeffBeta() {
        return this.coeff_beta;
    }

    public short[] getCoeffEta() {
        return this.coeff_eta;
    }

    public short[][] getCoeffGamma() {
        return this.coeff_gamma;
    }

    public int getOi() {
        return this.oi;
    }

    public int getVi() {
        return this.vi;
    }

    public int getViNext() {
        return this.viNext;
    }

    public int hashCode() {
        return (((((((((((this.vi * 37) + this.viNext) * 37) + this.oi) * 37) + Arrays.hashCode(this.coeff_alpha)) * 37) + Arrays.hashCode(this.coeff_beta)) * 37) + Arrays.hashCode(this.coeff_gamma)) * 37) + Arrays.hashCode(this.coeff_eta);
    }

    public short[][] plugInVinegars(short[] sArr) {
        int i7 = this.oi;
        int i8 = 0;
        short[][] sArr2 = (short[][]) Array.newInstance((Class<?>) Short.TYPE, i7, i7 + 1);
        short[] sArr3 = new short[this.oi];
        for (int i9 = 0; i9 < this.oi; i9++) {
            for (int i10 = 0; i10 < this.vi; i10++) {
                for (int i11 = 0; i11 < this.vi; i11++) {
                    sArr3[i9] = GF2Field.addElem(sArr3[i9], GF2Field.multElem(GF2Field.multElem(this.coeff_beta[i9][i10][i11], sArr[i10]), sArr[i11]));
                }
            }
        }
        for (int i12 = 0; i12 < this.oi; i12++) {
            for (int i13 = 0; i13 < this.oi; i13++) {
                for (int i14 = 0; i14 < this.vi; i14++) {
                    short sMultElem = GF2Field.multElem(this.coeff_alpha[i12][i13][i14], sArr[i14]);
                    short[] sArr4 = sArr2[i12];
                    sArr4[i13] = GF2Field.addElem(sArr4[i13], sMultElem);
                }
            }
        }
        for (int i15 = 0; i15 < this.oi; i15++) {
            for (int i16 = 0; i16 < this.vi; i16++) {
                sArr3[i15] = GF2Field.addElem(sArr3[i15], GF2Field.multElem(this.coeff_gamma[i15][i16], sArr[i16]));
            }
        }
        for (int i17 = 0; i17 < this.oi; i17++) {
            for (int i18 = this.vi; i18 < this.viNext; i18++) {
                short[] sArr5 = sArr2[i17];
                int i19 = this.vi;
                sArr5[i18 - i19] = GF2Field.addElem(this.coeff_gamma[i17][i18], sArr5[i18 - i19]);
            }
        }
        for (int i20 = 0; i20 < this.oi; i20++) {
            sArr3[i20] = GF2Field.addElem(sArr3[i20], this.coeff_eta[i20]);
        }
        while (true) {
            int i21 = this.oi;
            if (i8 >= i21) {
                return sArr2;
            }
            sArr2[i8][i21] = sArr3[i8];
            i8++;
        }
    }

    public Layer(int i7, int i8, SecureRandom secureRandom) {
        this.vi = i7;
        this.viNext = i8;
        int i9 = i8 - i7;
        this.oi = i9;
        int[] iArr = {i9, i9, i7};
        Class cls = Short.TYPE;
        this.coeff_alpha = (short[][][]) Array.newInstance((Class<?>) cls, iArr);
        int i10 = this.oi;
        int i11 = this.vi;
        this.coeff_beta = (short[][][]) Array.newInstance((Class<?>) cls, i10, i11, i11);
        this.coeff_gamma = (short[][]) Array.newInstance((Class<?>) cls, this.oi, this.viNext);
        int i12 = this.oi;
        this.coeff_eta = new short[i12];
        for (int i13 = 0; i13 < i12; i13++) {
            for (int i14 = 0; i14 < this.oi; i14++) {
                for (int i15 = 0; i15 < this.vi; i15++) {
                    this.coeff_alpha[i13][i14][i15] = (short) (secureRandom.nextInt() & 255);
                }
            }
        }
        for (int i16 = 0; i16 < i12; i16++) {
            for (int i17 = 0; i17 < this.vi; i17++) {
                for (int i18 = 0; i18 < this.vi; i18++) {
                    this.coeff_beta[i16][i17][i18] = (short) (secureRandom.nextInt() & 255);
                }
            }
        }
        for (int i19 = 0; i19 < i12; i19++) {
            for (int i20 = 0; i20 < this.viNext; i20++) {
                this.coeff_gamma[i19][i20] = (short) (secureRandom.nextInt() & 255);
            }
        }
        for (int i21 = 0; i21 < i12; i21++) {
            this.coeff_eta[i21] = (short) (secureRandom.nextInt() & 255);
        }
    }
}
