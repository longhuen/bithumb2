package com.raon.lockmodule.core;

import com.raon.lockmodule.g.pat_ob;
import com.raonsecure.common.logger.OnePassLogger;
import com.xshield.dc;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Properties;
import org.json.JSONObject;
import org.spongycastle.pqc.math.linearalgebra.Matrix;

/* JADX INFO: loaded from: classes4.dex */
public class pat_ha {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final String f121849o = "P_DATA";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Properties f121850h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private JSONObject f121851i;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final String f121852q;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private String f121853v;

    public pat_ha(String str) throws Throwable {
        String strM986 = dc.m986(1246994064);
        this.f121852q = strM986;
        OnePassLogger.d(strM986, strM986, M(dc.m990(1111919769)));
        if (str.equals("")) {
            OnePassLogger.w(strM986, strM986, pat_ja.H("L\u0013F\u001fd\u001bG\u001f\n\u0013YZD\u000fF\u0016"));
            OnePassLogger.d(strM986, strM986, M("U;T"));
            return;
        }
        StringBuilder sbInsert = new StringBuilder().insert(0, pat_ja.H("L\u0013F\u001fd\u001bG\u001f\n\u0013YZ"));
        sbInsert.append(str);
        OnePassLogger.i(strM986, strM986, sbInsert.toString());
        this.f121853v = str;
        this.f121850h = new Properties();
        try {
            String strH = H(f121849o);
            if (strH != null) {
                this.f121851i = new JSONObject(strH);
            } else {
                this.f121851i = new JSONObject();
            }
        } catch (Exception e7) {
            StringBuilder sbInsert2 = new StringBuilder().insert(0, M("U-S0@!Y:^uY&\u0010"));
            sbInsert2.append(e7.getMessage());
            OnePassLogger.e(strM986, strM986, sbInsert2.toString());
            OnePassLogger.e(strM986, strM986, pat_ja.f121860h);
            this.f121851i = new JSONObject();
        }
        OnePassLogger.d(strM986, strM986, pat_ja.H("\u001fD\u001e"));
    }

    public static String M(String str) {
        int length = str.length();
        char[] cArr = new char[length];
        int i7 = length - 1;
        while (i7 >= 0) {
            int i8 = i7 - 1;
            cArr[i7] = (char) (str.charAt(i7) ^ '0');
            if (i8 < 0) {
                break;
            }
            i7 -= 2;
            cArr[i8] = (char) (str.charAt(i8) ^ Matrix.MATRIX_TYPE_RANDOM_UT);
        }
        return new String(cArr);
    }

    public boolean H(pat_ob pat_obVar) throws Throwable {
        String strH = pat_ja.H("C\u0014Y\u001fX\u000en\u001b^\u001b");
        String strM = M(dc.m990(1111919769));
        String strM986 = dc.m986(1246994064);
        OnePassLogger.d(strM986, strH, strM);
        String strM998 = dc.m998(2051818647);
        try {
            if (pat_obVar == null) {
                OnePassLogger.w(strM986, pat_ja.H("C\u0014Y\u001fX\u000en\u001b^\u001b"), M("1Q!QuY&\u0010;E9\\"));
                OnePassLogger.d(strM986, pat_ja.H("C\u0014Y\u001fX\u000en\u001b^\u001b"), M(strM998));
                return false;
            }
            this.f121851i.put(pat_obVar.M() + "", pat_obVar.m468H());
            boolean zH = H(f121849o, this.f121851i.toString());
            OnePassLogger.d(strM986, pat_ja.H("C\u0014Y\u001fX\u000en\u001b^\u001b"), M(strM998));
            return zH;
        } catch (Exception e7) {
            OnePassLogger.e(strM986, pat_ja.H("C\u0014Y\u001fX\u000en\u001b^\u001b"), e7.getMessage());
            OnePassLogger.e(strM986, M("<^&U'D\u0011Q!Q"), pat_ja.f121868p);
            OnePassLogger.d(strM986, pat_ja.H("C\u0014Y\u001fX\u000en\u001b^\u001b"), M(strM998));
            return false;
        }
    }

    /* JADX INFO: renamed from: H, reason: collision with other method in class */
    public boolean m455H(int i7) throws Throwable {
        String strM = M("'U8_#U\u0011Q!Q");
        String strH = pat_ja.H("\t^\u001bX\u000e");
        String strM986 = dc.m986(1246994064);
        OnePassLogger.d(strM986, strM, strH);
        try {
            if (i7 < 0) {
                OnePassLogger.w(strM986, M("'U8_#U\u0011Q!Q"), pat_ja.H("\u0013D\u001eO\u0002\n\u0013YZD\u000fF\u0016"));
                OnePassLogger.d(strM986, M("'U8_#U\u0011Q!Q"), pat_ja.H("\u001fD\u001e"));
                return false;
            }
            String strM2 = M("'U8_#U\u0011Q!Q");
            StringBuilder sbInsert = new StringBuilder().insert(0, pat_ja.H("\u0013D\u001eO\u0002\n\u0013YZ"));
            sbInsert.append(i7);
            OnePassLogger.i(strM986, strM2, sbInsert.toString());
            this.f121851i.remove(i7 + "");
            boolean zH = H(f121849o, this.f121851i.toString());
            OnePassLogger.d(strM986, M("'U8_#U\u0011Q!Q"), pat_ja.H("\u001fD\u001e"));
            return zH;
        } catch (Exception e7) {
            String strM3 = M("'U8_#U\u0011Q!Q");
            StringBuilder sbInsert2 = new StringBuilder().insert(0, pat_ja.H("\u001fR\u0019O\n^\u0013E\u0014\n\u0013YZ"));
            sbInsert2.append(e7.getMessage());
            OnePassLogger.e(strM986, strM3, sbInsert2.toString());
            OnePassLogger.d(strM986, M("'U8_#U\u0011Q!Q"), pat_ja.H("\u001fD\u001e"));
            return false;
        }
    }

    /* JADX INFO: renamed from: H, reason: collision with other method in class */
    public boolean m454H() throws Throwable {
        String strM = M("B0]:F0q9\\\u0011Q!Q");
        String strH = pat_ja.H("\t^\u001bX\u000e");
        String strM986 = dc.m986(1246994064);
        OnePassLogger.d(strM986, strM, strH);
        try {
            JSONObject jSONObject = new JSONObject();
            this.f121851i = jSONObject;
            boolean zH = H(f121849o, jSONObject.toString());
            OnePassLogger.d(strM986, M("B0]:F0q9\\\u0011Q!Q"), pat_ja.H("\u001fD\u001e"));
            return zH;
        } catch (Exception e7) {
            String strM2 = M("B0]:F0q9\\\u0011Q!Q");
            StringBuilder sbInsert = new StringBuilder().insert(0, pat_ja.H("\u001fR\u0019O\n^\u0013E\u0014\n\u0013YZ"));
            sbInsert.append(e7.getMessage());
            OnePassLogger.e(strM986, strM2, sbInsert.toString());
            OnePassLogger.d(strM986, M("B0]:F0q9\\\u0011Q!Q"), pat_ja.H("\u001fD\u001e"));
            return false;
        }
    }

    public pat_ob H(int i7) {
        String strM = M("W0D\u0011Q!Q");
        String strH = pat_ja.H("\t^\u001bX\u000e");
        String strM986 = dc.m986(1246994064);
        OnePassLogger.d(strM986, strM, strH);
        if (i7 < 0) {
            String strM2 = M("W0D\u0011Q!Q");
            StringBuilder sbInsert = new StringBuilder().insert(0, pat_ja.H("\u0013D\u001eO\u0002\n\u0013YZ"));
            sbInsert.append(i7);
            OnePassLogger.w(strM986, strM2, sbInsert.toString());
            OnePassLogger.d(strM986, M("W0D\u0011Q!Q"), pat_ja.H("\u001fD\u001e"));
            return null;
        }
        String strM3 = M("W0D\u0011Q!Q");
        StringBuilder sbInsert2 = new StringBuilder().insert(0, pat_ja.H("\u0013D\u001eO\u0002\n\u0013YZ"));
        sbInsert2.append(i7);
        OnePassLogger.i(strM986, strM3, sbInsert2.toString());
        try {
            JSONObject jSONObject = (JSONObject) this.f121851i.get(i7 + "");
            int i8 = jSONObject.getInt("PATTERN_INDEX");
            String string = jSONObject.getString("PATTERN_ID");
            int i9 = jSONObject.getInt("PATTERN_WRONG");
            String string2 = jSONObject.getString("PATTERN_HASH");
            String string3 = jSONObject.getString("PATTERN_SR");
            String string4 = jSONObject.getString("PATTERN_TIME");
            String string5 = jSONObject.getString("PATTERN_RESOLVE1");
            String string6 = jSONObject.getString("PATTERN_RESOLVE2");
            String string7 = jSONObject.getString("PATTERN_RESOLVE3");
            pat_ob pat_obVar = new pat_ob(i8, string, string2, string3, i9, string4, string5, string6, string7);
            String strH2 = pat_ja.H("\u001dO\u000en\u001b^\u001b");
            StringBuilder sbInsert3 = new StringBuilder().insert(0, M("\u0010~\u0016\u0010\u001dq\u0006xuY&\u0010"));
            sbInsert3.append(string2);
            OnePassLogger.i(strM986, strH2, sbInsert3.toString());
            String strH3 = pat_ja.H("\u001dO\u000en\u001b^\u001b");
            StringBuilder sbInsert4 = new StringBuilder().insert(0, M("\u0010~\u0016\u0010\u0006buY&\u0010"));
            sbInsert4.append(string3);
            OnePassLogger.i(strM986, strH3, sbInsert4.toString());
            String strH4 = pat_ja.H("\u001dO\u000en\u001b^\u001b");
            StringBuilder sbInsert5 = new StringBuilder().insert(0, M("G'_;WuS:E;DuY&\u0010"));
            sbInsert5.append(i9);
            OnePassLogger.i(strM986, strH4, sbInsert5.toString());
            String strH5 = pat_ja.H("\u001dO\u000en\u001b^\u001b");
            StringBuilder sbInsert6 = new StringBuilder().insert(0, M("!Y8UuY&\u0010"));
            sbInsert6.append(string4);
            OnePassLogger.i(strM986, strH5, sbInsert6.toString());
            String strH6 = pat_ja.H("\u001dO\u000en\u001b^\u001b");
            StringBuilder sbInsert7 = new StringBuilder().insert(0, M("\u0007u\u0006\u007f\u0019f\u0010\u0001uY&\u0010"));
            sbInsert7.append(string5);
            OnePassLogger.i(strM986, strH6, sbInsert7.toString());
            String strH7 = pat_ja.H("\u001dO\u000en\u001b^\u001b");
            StringBuilder sbInsert8 = new StringBuilder().insert(0, M("\u0007u\u0006\u007f\u0019f\u0010\u0002uY&\u0010"));
            sbInsert8.append(string6);
            OnePassLogger.i(strM986, strH7, sbInsert8.toString());
            String strH8 = pat_ja.H("\u001dO\u000en\u001b^\u001b");
            StringBuilder sbInsert9 = new StringBuilder().insert(0, M("\u0007u\u0006\u007f\u0019f\u0010\u0003uY&\u0010"));
            sbInsert9.append(string7);
            OnePassLogger.i(strM986, strH8, sbInsert9.toString());
            OnePassLogger.d(strM986, M("W0D\u0011Q!Q"), pat_ja.H("\u001fD\u001e"));
            return pat_obVar;
        } catch (Exception e7) {
            String strH9 = pat_ja.H("\u001dO\u000en\u001b^\u001b");
            StringBuilder sbInsert10 = new StringBuilder().insert(0, M("U-S0@!Y:^uY&\u0010"));
            sbInsert10.append(e7.getMessage());
            OnePassLogger.e(strM986, strH9, sbInsert10.toString());
            OnePassLogger.e(strM986, pat_ja.H("\u001dO\u000en\u001b^\u001b"), pat_ja.f121872t);
            OnePassLogger.d(strM986, M("W0D\u0011Q!Q"), pat_ja.H("\u001fD\u001e"));
            return null;
        }
    }

    public int H() {
        String strH = pat_ja.H("\u001dO\u000ey\u0013P\u001f");
        StringBuilder sbInsert = new StringBuilder().insert(0, M("&Y/UuY&\u0010"));
        sbInsert.append(this.f121851i.length());
        OnePassLogger.i(dc.m986(1246994064), strH, sbInsert.toString());
        return this.f121851i.length();
    }

    private /* synthetic */ boolean H(String str, String str2) throws Throwable {
        boolean z7;
        boolean z8;
        FileWriter fileWriter;
        String strM998 = dc.m998(2051818647);
        OnePassLogger.d("FileProperty", M("&Q#U\u0005B:@0B!I"), pat_ja.H("\t^\u001bX\u000e"));
        String strM = M("&Q#U\u0005B:@0B!I");
        StringBuilder sbInsert = new StringBuilder().insert(0, pat_ja.H("Y\u000eX1O\u0003d\u001bG\u001f\n\u0013YZ"));
        sbInsert.append(str);
        OnePassLogger.i("FileProperty", strM, sbInsert.toString());
        String strM2 = M("&Q#U\u0005B:@0B!I");
        StringBuilder sbInsert2 = new StringBuilder().insert(0, pat_ja.H("Y\u000eX,K\u0016_\u001f\n\u0013YZ"));
        sbInsert2.append(str2);
        OnePassLogger.i("FileProperty", strM2, sbInsert2.toString());
        if (!this.f121853v.equals("") && this.f121853v != null) {
            if (!str.equals("")) {
                if (!str2.equals("")) {
                    FileWriter fileWriter2 = null;
                    try {
                        FileInputStream fileInputStream = new FileInputStream(this.f121853v);
                        this.f121850h.load(fileInputStream);
                        fileInputStream.close();
                        this.f121850h.setProperty(str, str2);
                        FileOutputStream fileOutputStream = new FileOutputStream(this.f121853v);
                        this.f121850h.store(fileOutputStream, (String) null);
                        fileOutputStream.close();
                        z7 = false;
                        z8 = true;
                    } catch (FileNotFoundException e7) {
                        String strM3 = M("&Q#U\u0005B:@0B!I");
                        StringBuilder sbInsert3 = new StringBuilder().insert(0, pat_ja.H("\u001fR\u0019O\n^\u0013E\u0014\n\u0013YZ"));
                        sbInsert3.append(e7.getMessage());
                        OnePassLogger.e("FileProperty", strM3, sbInsert3.toString());
                        OnePassLogger.e("FileProperty", M("&Q#U\u0005B:@0B!I"), pat_ja.f121859g);
                        z7 = true;
                        z8 = false;
                    } catch (Exception e8) {
                        String strH = pat_ja.H("Y\u001b\\\u001fz\bE\nO\b^\u0003");
                        StringBuilder sbInsert4 = new StringBuilder().insert(0, M("U-S0@!Y:^uY&\u0010"));
                        sbInsert4.append(e8.getMessage());
                        OnePassLogger.e("FileProperty", strH, sbInsert4.toString());
                        OnePassLogger.d("FileProperty", pat_ja.H("Y\u001b\\\u001fz\bE\nO\b^\u0003"), M(strM998));
                        return false;
                    }
                    try {
                        if (z7) {
                            try {
                                fileWriter = new FileWriter(this.f121853v, true);
                            } catch (IOException e9) {
                                e = e9;
                            }
                            try {
                                StringBuilder sbInsert5 = new StringBuilder().insert(0, str);
                                sbInsert5.append(pat_ja.H("G"));
                                sbInsert5.append(str2);
                                sbInsert5.append(System.getProperty(M("9Y;U{C0@4B4D:B")));
                                fileWriter.write(sbInsert5.toString());
                                try {
                                    fileWriter.close();
                                } catch (IOException e10) {
                                    String strH2 = pat_ja.H("Y\u001b\\\u001fz\bE\nO\b^\u0003");
                                    StringBuilder sbInsert6 = new StringBuilder().insert(0, M("U-S0@!Y:^uY&\u0010"));
                                    sbInsert6.append(e10.getMessage());
                                    OnePassLogger.e("FileProperty", strH2, sbInsert6.toString());
                                    OnePassLogger.d("FileProperty", pat_ja.H("Y\u001b\\\u001fz\bE\nO\b^\u0003"), M(strM998));
                                    return false;
                                }
                            } catch (IOException e11) {
                                e = e11;
                                fileWriter2 = fileWriter;
                                String strH3 = pat_ja.H("Y\u001b\\\u001fz\bE\nO\b^\u0003");
                                StringBuilder sbInsert7 = new StringBuilder().insert(0, M("U-S0@!Y:^uY&\u0010"));
                                sbInsert7.append(e.getMessage());
                                OnePassLogger.e("FileProperty", strH3, sbInsert7.toString());
                                OnePassLogger.d("FileProperty", pat_ja.H("Y\u001b\\\u001fz\bE\nO\b^\u0003"), M(strM998));
                                if (fileWriter2 != null) {
                                    try {
                                        fileWriter2.close();
                                        return false;
                                    } catch (IOException e12) {
                                        String strH4 = pat_ja.H("Y\u001b\\\u001fz\bE\nO\b^\u0003");
                                        StringBuilder sbInsert8 = new StringBuilder().insert(0, M("U-S0@!Y:^uY&\u0010"));
                                        sbInsert8.append(e12.getMessage());
                                        OnePassLogger.e("FileProperty", strH4, sbInsert8.toString());
                                        OnePassLogger.d("FileProperty", pat_ja.H("Y\u001b\\\u001fz\bE\nO\b^\u0003"), M(strM998));
                                        return false;
                                    }
                                }
                                return false;
                            } catch (Throwable th) {
                                th = th;
                                fileWriter2 = fileWriter;
                                if (fileWriter2 != null) {
                                    try {
                                        fileWriter2.close();
                                    } catch (IOException e13) {
                                        String strH5 = pat_ja.H("Y\u001b\\\u001fz\bE\nO\b^\u0003");
                                        StringBuilder sbInsert9 = new StringBuilder().insert(0, M("U-S0@!Y:^uY&\u0010"));
                                        sbInsert9.append(e13.getMessage());
                                        OnePassLogger.e("FileProperty", strH5, sbInsert9.toString());
                                        OnePassLogger.d("FileProperty", pat_ja.H("Y\u001b\\\u001fz\bE\nO\b^\u0003"), M(strM998));
                                        return false;
                                    }
                                }
                                throw th;
                            }
                        }
                        OnePassLogger.d("FileProperty", pat_ja.H("Y\u001b\\\u001fz\bE\nO\b^\u0003"), M(strM998));
                        return z8;
                    } catch (Throwable th2) {
                        th = th2;
                    }
                } else {
                    OnePassLogger.w("FileProperty", M("&Q#U\u0005B:@0B!I"), pat_ja.H("Y\u000eX,K\u0016_\u001f\n\u0013YZD\u000fF\u0016"));
                    OnePassLogger.d("FileProperty", M("&Q#U\u0005B:@0B!I"), pat_ja.H("\u001fD\u001e"));
                    return false;
                }
            } else {
                OnePassLogger.w("FileProperty", M("&Q#U\u0005B:@0B!I"), pat_ja.H("Y\u000eX1O\u0003d\u001bG\u001f\n\u0013YZD\u000fF\u0016"));
                OnePassLogger.d("FileProperty", M("&Q#U\u0005B:@0B!I"), pat_ja.H("\u001fD\u001e"));
                return false;
            }
        } else {
            OnePassLogger.w("FileProperty", M("&Q#U\u0005B:@0B!I"), pat_ja.H("\u001cC\u0016OZD\u001bG\u001f\n\u0013YZD\u000fF\u0016"));
            OnePassLogger.d("FileProperty", M("&Q#U\u0005B:@0B!I"), pat_ja.H("\u001fD\u001e"));
            return false;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:58:0x013b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11, types: [java.io.FileInputStream] */
    /* JADX WARN: Type inference failed for: r2v13, types: [java.io.FileInputStream] */
    /* JADX WARN: Type inference failed for: r2v16, types: [java.io.FileInputStream, java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r2v5, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r3v15, types: [java.util.Properties] */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1, types: [java.io.FileInputStream] */
    /* JADX WARN: Type inference failed for: r6v2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private /* synthetic */ java.lang.String H(java.lang.String r11) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 402
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.raon.lockmodule.core.pat_ha.H(java.lang.String):java.lang.String");
    }
}
