package com.raon.lockmodule.core;

/* JADX INFO: loaded from: classes4.dex */
public class pat_ja {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f121855a = "failed to create KEY";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f121856b = "failed to Decrypt Pattern";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String f121857c = "failed to Insert Data";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final String f121858e = "no Registered Data";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final String f121859g = "데이터 파일이 존재하지 않습니다";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final String f121860h = "파일 로딩에 실패했습니다";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final String f121861i = "failed to Close SQL";

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final String f121862j = "filaed to generate DB Table";

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final String f121863k = "failed to Base64 Encoding";

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final String f121864l = "내부 오류입니다";

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final String f121865m = "no Key Value";

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final String f121866n = "failed to Open SQL";

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final String f121867o = "failed to Base64 Decoding";

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final String f121868p = "파일 저장에 실패했습니다";

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final String f121869q = "failed to create craete Key Store Instance";

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final String f121870r = "failed to Delete Data";

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final String f121871s = "failed to Encrypt";

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final String f121872t = "등록된 데이터가 없습니다";

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final String f121873u = "failed to Decrypt";

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final String f121874v = "failed to create SR";

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final String f121875w = "failed to Encrypt Pattern";

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final String f121876y = "failed to delete KEY";

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final String f121877z = "failed to create HASH";

    public static String H(String str) {
        int length = str.length();
        char[] cArr = new char[length];
        int i7 = length - 1;
        while (i7 >= 0) {
            int i8 = i7 - 1;
            cArr[i7] = (char) (str.charAt(i7) ^ 'z');
            if (i8 < 0) {
                break;
            }
            i7 -= 2;
            cArr[i8] = (char) (str.charAt(i8) ^ '*');
        }
        return new String(cArr);
    }
}
