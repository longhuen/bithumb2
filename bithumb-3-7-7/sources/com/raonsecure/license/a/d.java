package com.raonsecure.license.a;

import com.raonsecure.license.F;
import java.io.UnsupportedEncodingException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import kotlin.w0;

/* JADX INFO: loaded from: classes4.dex */
public final class d {
    private static /* synthetic */ int[] anyValidIdentifierName = {943196208, -399980320, 741149985, -1540979038, -871379005, -601960750, -1338801229, -1204254544, -1406169181, 1612726368, 1410680145, -1006123069, 1141130304, 1815039843, 1747667811, 1478183763, -1073495101, 1612857954, 808649523, -1271560783, 673777953, -1608482656, -534592798, -1540913245, -804011053, -1877900911, 269549841, 67503618, 471600144, -1136882512, 875955762, 1208699715, -332410909, -2012706688, 1814842464, -1473738592, 337053459, -1006320448, 336987666, -197868304, -1073560894, 1141196097, -534658591, -736704814, 1010765619, 1010634033, -1945203070, -1743222640, 673712160, 1276005954, -197736718, 1010699826, -1541044831, -130430479, 202181889, -601894957, -669464368, 673909539, 1680229986, 2017086066, 606537507, 741281571, -265174543, 1882342002, 1073889858, -736836400, 1073824065, -1073692480, 1882407795, 1680295779, -1406366560, -2012509309, -197670925, -1406300767, -2147450752, 471797523, -938816830, 741084192, -1473607006, 875824176, -804076846, 134941443, -332476702, -399914527, 1545424209, -1810594672, 404228112, -130496272, 1410811731, -1406234974, 134744064, -1006254655, 269681427, -871510591, -2079947134, -1204188751, -62926861, 2084392305, -1073626687, 808517937, -197802511, -2012575102, 1747602018, -1338932815, -804142639, 538968096, -736639021, 131586, 539099682, 67372032, 1747470432, 1882276209, 67569411, -669266989, -1675784815, -1743156847, 1612792161, -1136750926, -467220766, 1478052177, -602026543, 1343308113, -1877966704, -602092336, -1743091054, -1608285277, -1473541213, -804208432, -2147384959, 202313475, 1141327683, 404359698, -534527005, -332608288, -1945268863, -1136685133, -1810463086, 2017151859, 1545358416, -1608351070, -1608416863, 1612923747, 539165475, 1275940161, -938948416, -1675719022, -1675850608, 943327794, 202116096, 741215778, -1204122958, 1814974050, -1675653229, 1478117970, -265108750, -1877835118, -265042957, 1208568129, 2016954480, -871576384, 336921873, -130298893, 1882210416, 1949648241, 2084523891, 875889969, 269484048, 197379, 1680098400, 1814908257, -1006188862, 1949582448, -736770607, -1271626576, -399848734, 134809857, 1949714034, 404293905, -62992654, 1073758272, 269615634, -534724384, -1136816719, 67437825, -130364686, 65793, -265240336, 673843746, 1545490002, -1473672799, 1410745938, 1073955651, -2080012927, 336856080, -2012640895, -1743025261, -1338998608, -467286559, 1208502336, 2017020273, -1810397293, -63124240, 471731730, -2147319166, 539033889, -1945334656, 404425491, 1545555795, 1949779827, 1410614352, -1338867022, 471665937, 606405921, 1276071747, 0, 1141261890, -332542495, 1477986384, 1343373906, -399782941, 2084458098, -669332782, -938882623, -63058447, 808452144, -1810528879, 1680164193, 1010568240, -1271494990, -467352352, -1204057165, 2084326512, 202247682, 1343242320, 943262001, 606471714, 808583730, -2080078720, 1747536225, -1877769325, 876021555, -467154973, 606340128, -1541110624, -938751037, 1343439699, 134875650, -2079881341, -669398575, 1275874368, -2147253373, -1945137277, -871444798, 943393587, 1208633922, -1271429197};

    private /* synthetic */ byte[] anyValidIdentifierName(int i7, byte[] bArr) {
        byte[] bArr2 = new byte[20];
        int iRotl = b.rotl((byte) (bArr.length ^ 58), 3) & w0.f144910d;
        int i8 = (bArr[100] * 997) & 255;
        int[] iArr = anyValidIdentifierName;
        int[] iArr2 = {iRotl, i8, 64066 % (iArr[136] & 255), ((iArr[94] & 255) * 121 * b.rotr((byte) iArr[42], 7)) & 255, 138};
        int i9 = 0;
        while (i9 < 5) {
            byte[] bArrAnyValidIdentifierName = anyValidIdentifierName(anyValidIdentifierName[iArr2[i9]]);
            int i10 = i9 * 4;
            i9++;
            System.arraycopy(bArrAnyValidIdentifierName, 0, bArr2, i10, bArrAnyValidIdentifierName.length);
        }
        return bArr2;
    }

    public String checkIntegrity(String str) throws F {
        try {
            byte[] bArrDecode = m.decode(str.getBytes(com.raonsecure.license.d.C("a]r$\f")));
            if (bArrDecode == null) {
                throw new F(-202);
            }
            if (bArrDecode.length < 35) {
                throw new F(-201);
            }
            byte b7 = bArrDecode[0];
            byte[] bArr = new byte[20];
            System.arraycopy(bArrDecode, 1, bArr, 0, 20);
            int length = bArrDecode.length - 21;
            byte[] bArr2 = new byte[length];
            System.arraycopy(bArrDecode, 21, bArr2, 0, length);
            if (length == 0) {
                throw new F(-202);
            }
            if (!Arrays.equals(anyValidIdentifierName(bArr2, anyValidIdentifierName(b7, bArr2)), bArr)) {
                throw new F(-204);
            }
            try {
                return new String(bArr2, b.anyValidIdentifierName("\u0004l\u0017\u0015i"));
            } catch (UnsupportedEncodingException unused) {
                throw new F(-205);
            }
        } catch (UnsupportedEncodingException unused2) {
            throw new F(-205);
        }
    }

    public String genLicenseWithIntegrity(int i7, String str) throws F {
        try {
            byte[] bytes = str.getBytes(b.anyValidIdentifierName("\u0004l\u0017\u0015i"));
            byte[] bArr = new byte[bytes.length + 21];
            bArr[0] = (byte) i7;
            byte[] bArrAnyValidIdentifierName = anyValidIdentifierName(bytes, anyValidIdentifierName(i7, bytes));
            System.arraycopy(bArrAnyValidIdentifierName, 0, bArr, 1, bArrAnyValidIdentifierName.length);
            if (bArrAnyValidIdentifierName.length != 20) {
                throw new F(-204);
            }
            System.arraycopy(bytes, 0, bArr, 21, bytes.length);
            return new String(m.encode(bArr));
        } catch (UnsupportedEncodingException unused) {
            throw new F(-205);
        }
    }

    private /* synthetic */ byte[] anyValidIdentifierName(int i7) {
        return new byte[]{(byte) ((i7 >> 24) & 255), (byte) ((i7 >> 16) & 255), (byte) ((i7 >> 8) & 255), (byte) (i7 & 255)};
    }

    private /* synthetic */ byte[] anyValidIdentifierName(byte[] bArr, byte[] bArr2) {
        String strC = com.raonsecure.license.d.C("AYhWZ|H\u0005");
        SecretKeySpec secretKeySpec = new SecretKeySpec(bArr2, strC);
        Mac mac = null;
        try {
            mac = Mac.getInstance(strC);
            mac.init(secretKeySpec);
        } catch (InvalidKeyException e7) {
            e7.printStackTrace();
        } catch (NoSuchAlgorithmException e8) {
            e8.printStackTrace();
        }
        return mac.doFinal(bArr);
    }
}
