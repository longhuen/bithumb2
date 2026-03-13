package com.raonsecure.license;

/* JADX INFO: loaded from: classes4.dex */
public class d {
    public static final String FEATURE = "FEATURE";
    public static final String LICENSE = "LICENSE";
    public static final String LICENSE_INFO = "LICENSE_INFO";
    public static final String LICENSE_SCHEMA = "LICENSE_SCHEMA";

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    m f122221H;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    protected String f122222J;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected A f122224i = new A(this);
    protected K anyValidIdentifierName = new K(this);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected h[] f122223b = null;

    public static String C(String str) {
        int length = str.length();
        char[] cArr = new char[length];
        int i7 = length - 1;
        while (i7 >= 0) {
            int i8 = i7 - 1;
            cArr[i7] = (char) (str.charAt(i7) ^ '4');
            if (i8 < 0) {
                break;
            }
            i7 -= 2;
            cArr[i8] = (char) (str.charAt(i8) ^ '\t');
        }
        return new String(cArr);
    }

    private /* synthetic */ h F(String str) {
        if (str == null) {
            return null;
        }
        int i7 = 0;
        while (true) {
            h[] hVarArr = this.f122223b;
            if (i7 >= hVarArr.length) {
                return null;
            }
            h hVar = hVarArr[i7];
            String str2 = hVar.f122227H;
            if (str2 != null && str2.equals(str)) {
                return hVar;
            }
            i7++;
        }
    }

    private /* synthetic */ int anyValidIdentifierName(String str) {
        if (str != null) {
            try {
                if (str.length() != 0) {
                    return Integer.parseInt(str);
                }
            } catch (Exception unused) {
            }
        }
        return F.RSL_ERR_CHK_VALIDITY_CONVERT_TO_INT_FAIL;
    }

    public String getExpireDate() {
        return this.f122224i.f122184b;
    }

    public String[] getFeatureNames() {
        h[] hVarArr = this.f122223b;
        if (hVarArr == null || hVarArr.length == 0) {
            return null;
        }
        String[] strArr = new String[hVarArr.length];
        for (int i7 = 0; i7 < hVarArr.length; i7++) {
            strArr[i7] = hVarArr[i7].getFeatureName();
        }
        return strArr;
    }

    public String[] getFeature_AppId(String str) {
        if (F(str) != null) {
            return F(str).getAppId();
        }
        return null;
    }

    public String[] getFeature_Browser(String str) {
        if (F(str) != null) {
            return F(str).getBrowser();
        }
        return null;
    }

    public int getFeature_DeviceCount(String str) {
        return F(str) != null ? anyValidIdentifierName(F(str).getUserCount()) : F.RSL_ERR_CHK_VALIDITY_INVALID_FEATURE_NAME;
    }

    public String getFeature_ExpireDate(String str) {
        if (str == null || this.f122223b == null) {
            return null;
        }
        int i7 = 0;
        while (true) {
            h[] hVarArr = this.f122223b;
            if (i7 >= hVarArr.length) {
                return null;
            }
            h hVar = hVarArr[i7];
            String str2 = hVar.f122227H;
            if (str2 != null && str2.equals(str)) {
                return hVar.getExpiredDate();
            }
            i7++;
        }
    }

    public String getFeature_Options(String str) {
        if (F(str) != null) {
            return F(str).getOptions();
        }
        return null;
    }

    public int getFeature_UserCount(String str) {
        return F(str) != null ? anyValidIdentifierName(F(str).getUserCount()) : F.RSL_ERR_CHK_VALIDITY_INVALID_FEATURE_NAME;
    }

    public String getIssuedDate() {
        return this.f122224i.f122187k;
    }

    public String getIssuer() {
        return this.f122224i.f122181E;
    }

    public String getLicenseCode() {
        return this.f122224i.anyValidIdentifierName;
    }

    public String getLicenseData() {
        return this.f122222J;
    }

    public String getLicenseType() {
        return this.f122224i.f122182H;
    }

    public String getProductName() {
        return this.f122224i.f122188m;
    }

    public String getProductVersion() {
        return this.f122224i.f122186i;
    }

    public String getResponse() {
        return this.f122221H.anyValidIdentifierName;
    }

    public String[] getSchema_AppId() {
        return this.anyValidIdentifierName.anyValidIdentifierName;
    }

    public String[] getSchema_Browser() {
        return this.anyValidIdentifierName.f122198i;
    }

    public int getSchema_CpuCoreCount() {
        return anyValidIdentifierName(this.anyValidIdentifierName.f122190E);
    }

    public int getSchema_DeviceCount() {
        return anyValidIdentifierName(this.anyValidIdentifierName.f122189A);
    }

    public String[] getSchema_Domain() {
        return this.anyValidIdentifierName.f122194M;
    }

    public String[] getSchema_HostId() {
        return this.anyValidIdentifierName.f122200m;
    }

    public String[] getSchema_Ip() {
        return this.anyValidIdentifierName.f122199k;
    }

    public String[] getSchema_Mac() {
        return this.anyValidIdentifierName.f122193K;
    }

    public String getSchema_Options() {
        return this.anyValidIdentifierName.f122195b;
    }

    public String[] getSchema_Os() {
        return this.anyValidIdentifierName.f122196e;
    }

    public int getSchema_UserCount() {
        return anyValidIdentifierName(this.anyValidIdentifierName.f122192J);
    }

    public int getSchema_WasInstanceCount() {
        return anyValidIdentifierName(this.anyValidIdentifierName.f122197h);
    }

    public String getSiteCode() {
        return this.f122224i.f122185e;
    }

    public String getSiteName() {
        return this.f122224i.f122183J;
    }
}
